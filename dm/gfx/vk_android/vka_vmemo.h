// Recording-thread 4-way set-associative texture view memo (from cherry-native 7fe510d1, adapted for Peanuts Mali vksm_stamp + resolved VkFormat).
// Single-writer on the recording thread: vm_lookup promotes hits to row[0] (MRU) without locking.
#ifndef VKA_VMEMO_H
#define VKA_VMEMO_H

#include <stddef.h>
#include <stdint.h>
#include "vka_smap.h"

enum { VM_SETS = 2048, VM_WAYS = 4 };

typedef struct {
    int id;
    uint8_t dim;
    uint32_t ver, gen;
    void *im;
    uint64_t v;
    uint32_t fmt;
    vksm_stamp stamp;
} vmemo;

typedef struct {
    vmemo e[VM_SETS][VM_WAYS];
    uint8_t rr[VM_SETS];
} vm_tab;

static inline unsigned vm_set_idx(int id, uint8_t dim) {
    uint32_t h = (uint32_t)id * 2654435761u ^ ((uint32_t)dim * 0x9e3779b9u);
    return (h ^ (h >> 11)) & (VM_SETS - 1u);
}

static inline int vm_ways_clamp(int w) {
    return w < 1 ? 1 : (w > VM_WAYS ? VM_WAYS : w);
}

static inline vmemo *vm_lookup(vm_tab *t, int id, uint8_t dim, uint32_t ver, uint32_t gen, int ways,
                               const vksm_epochs epochs) {
    unsigned s = vm_set_idx(id, dim);
    vmemo *row = t->e[s];
    int nw = vm_ways_clamp(ways);
    for (int i = 0; i < nw; i++) {
        if (row[i].id == id && row[i].dim == dim && row[i].ver == ver && row[i].gen == gen &&
            (!epochs || vksm_stamp_valid(epochs, row[i].stamp))) {
            if (i > 0) {
                vmemo hit = row[i];
                row[i] = row[0];
                row[0] = hit;
            }
            return &row[0];
        }
    }
    return NULL;
}

static inline vmemo *vm_store(vm_tab *t, int id, uint8_t dim, uint32_t ver, uint32_t gen,
                              void *im, uint64_t v, uint32_t fmt, vksm_stamp stamp, int ways) {
    unsigned s = vm_set_idx(id, dim);
    vmemo *row = t->e[s];
    int nw = vm_ways_clamp(ways), slot = -1;
    for (int i = 0; i < nw; i++) {
        if (row[i].id == id && row[i].dim == dim) { slot = i; break; }
    }
    if (slot < 0) {
        for (int i = 0; i < nw; i++) {
            if (row[i].gen != gen || !row[i].id) { slot = i; break; }
        }
    }
    if (slot < 0) {
        slot = t->rr[s] % nw;
        t->rr[s] = (uint8_t)(t->rr[s] + 1);
    }
    row[slot] = (vmemo){id, dim, ver, gen, im, v, fmt, stamp};
    return &row[slot];
}

#endif
