<p align="center">
  <img src="assets/valhall_native_banner.png" alt="Valhall Native — Mali Vulkan Performance" width="100%">
</p>

# Valhall Native

**Valhall Native** is a 100% free, open-source (**GPL-3.0**) native Android runner focused exclusively on **ARM Mali & Immortalis GPUs** (MediaTek Dimensity/Helio, Google Tensor, Exynos Mali).

It builds on the Mali Vulkan optimization stack, TBDR tuning, and console-oriented UX designed for handhelds and mobile devices without proprietary graphics workarounds.

> **Disclaimer:** Valhall Native does **not** include games, cryptographic keys, BIOS, or firmware. Users must provide legally obtained backups and system files from their own hardware. Not affiliated with Arm Ltd.

---

## Key Features / Características principales

* **ARM Mali / Immortalis Vulkan Optimization Stack:**
  * AHardwareBuffer dmabuf guest memory aliasing (`VK_EXT_map_memory_placed` fallback) with tuned memory budgets.
  * CPU & GPU compute BC1–BC7 texture decoding + `BC1/2/3/7 → ASTC 4×4` transcoding (`DM_VK_ASTC_UNORM8`).
  * TBDR render-pass optimizations (`DM_VK_MALI_LOAD_DC=1`, scoped pass barriers, `vka_ub_defer`, 4-way set-associative texture view memo, off-prime background shader compilation).
  * Hardware errata guards for Mali-G615/G715 (`DM_VK_MALI_NO_AFBC`, `DM_VK_MALI_KEEP_RTVIEW`, Arm Erratum 3786926).
* **SoC Auto-Optimization (`Auto-optimización por SoC`):**
  * Automatically detects the SoC/GPU tier (High-End, Mid-Range, Entry Mali) and applies per-chip and per-title defaults while always letting manual settings and `env.txt` win.
  * For *The Legend of Zelda: Breath of the Wild* (`01007EF00011E000`) on compatible Mali Valhall/5th-Gen GPUs (G310–G720), Auto-Optimization temporarily bundles and activates **MaliSX2 0.7.0 (Valhall Fix)** by default (unless you pick another GPU driver in Settings or `env.txt`), with classic Mesa Valhall shader compiler + cross-subqueue barrier fixes to eliminate sky/cloud/fog flickering at 30 fps.
* **Valhall Forge UI & Big Picture Console Mode:**
  * Deep Obsidian + Amber Gold + Glacial Ice dark/light themes (**Valhall Forge** & **Valhall Frost**) with automatic **English / Spanish** system localization.
* **Experimental Tester Channel:**
  * Opt-in `-expN` pre-release channel (`docs/EXPERIMENTAL_RELEASES.md`) for targeted community testing before general release.

---

## Support & Community / Comunidad y Apoyo

* **Repository & Releases:** https://github.com/NeeKinG-bot/valhall-native
* **Telegram Community:** https://t.me/+8hu4DaOdrIw5NDJh
* **Bug Reports & Logs:** https://github.com/NeeKinG-bot/valhall-native/issues
* **Voluntary Support (100% Free Forever, Zero Paywalls):** https://ko-fi.com/neeking

---

## Credits & License

Valhall Native is released under **GPL-3.0**.

* **Valhall Native (Mali Fork):** Maintained by **NeeKinG**
* **Bundled BOTW GPU Driver (Temporary Integration):** **MaliSX2 0.7.0 (Valhall Fix)** (`Copyright (c) 2026 ARMSX2 and bmdhacks`, **MIT License**, https://github.com/bmdhacks/malisx2) built with **Mesa** (`MIT`), patched for Valhall Native (classic Mesa Valhall compiler default + cross-subqueue barrier fix).
* **Upstream Lineage:** Fork of **Peanuts Native** (`igawa6`, GPL-3.0) and **Banana Native** (`moceure`, GPL-3.0), based on **nxnative** (`seedds`, MIT). Frame generation components from **Eden** / `lsfg-vk` (`GPL-3.0-or-later`).
* See [UPSTREAM_README.md](UPSTREAM_README.md), [android/NOTICE.md](android/NOTICE.md), and [dm/third_party/README.md](dm/third_party/README.md) for full upstream documentation and third-party licenses.
