<p align="center">
  <img src="assets/valhall_native_banner.png" alt="Valhall Native — Mali Vulkan Performance" width="100%">
</p>

# Valhall Native

**Valhall Native** is a 100% free, open-source (**GPL-3.0**) native Android runner focused exclusively on **ARM Mali & Immortalis GPUs** (MediaTek Dimensity/Helio, Google Tensor, Exynos Mali).

It builds on the Mali Vulkan optimization stack, TBDR tuning, and console-oriented UX designed for handhelds and mobile devices without proprietary graphics workarounds.

> **Disclaimer:** Valhall Native does **not** include games, cryptographic keys, BIOS, or firmware. Users must provide legally obtained backups and system files from their own hardware. Not affiliated with Arm Ltd.

---

## Key Features / Características principales (v2.0.0)

* **Peanuts Native `0.2.0` Core Base (197 Games):**
  * Built on top of **Peanuts Native 0.2.0** (`v0.2.0-1`) with upstream game fixes, shader/pipeline improvements, and 197 supported title profiles.
* **ARM Mali / Immortalis Vulkan Optimization Stack:**
  * AHardwareBuffer dmabuf guest memory aliasing (`VK_EXT_map_memory_placed` fallback) with tuned memory budgets and 6–8 GB **Anti-OOM Guard** (`DM_MEM_FILEBACK`).
  * CPU & GPU compute BC1–BC7 texture decoding + `BC1/2/3/7 → ASTC 4×4` transcoding (`DM_VK_ASTC_UNORM8`).
  * TBDR render-pass optimizations (`DM_VK_MALI_LOAD_DC=1`, scoped pass barriers, `vka_ub_defer`, 4-way set-associative texture view memo, off-prime background shader compilation) + **Thermal Guard** (`DM_VK_THERMAL_BG_C=72`).
  * Hardware errata guards for Mali-G615/G715 (`DM_VK_MALI_NO_AFBC`, `DM_VK_MALI_KEEP_RTVIEW`, Arm Erratum 3786926).
  * Title-specific Mali fixes integrated: **Tears of the Kingdom** BC texture/water/torch rendering fix (`vka_tex.c`), **Crash Team Racing Nitro-Fueled** audio clock fix (`PN_AUDIO_FOLLOW=0`), and MediaTek thread-name sanitization (`plat_android.c`) fixing touch crashes in **Super Mario Odyssey**.
* **SoC Auto-Optimization & Remote Profiles (`Auto-optimización por SoC`):**
  * Automatically detects the SoC/GPU tier (High-End, Mid-Range, Entry Mali) and fetches remote per-title tuning updates from `mali_profiles.json` while always letting manual settings and `env.txt` win.
  * For **Breath of the Wild** (`01007EF00011E000`), **Tears of the Kingdom** (`0100F2C0115B6000`), and **Super Mario Odyssey** (`0100000000010000`) on compatible Mali Valhall/5th-Gen GPUs (G310–G720), bundles and activates **MaliSX2 0.7.0 (Valhall Fix)** by default (unless you pick another driver in Settings or `env.txt`), with separate shader/pipeline caches per driver.
* **Valhall Forge UI, Compact HUD & Diagnostics:**
  * Deep Obsidian + Amber Gold + Glacial Ice dark/light themes (**Valhall Forge** & **Valhall Frost**), full **Spanish / English** localization, and clean Valhall branding throughout.
  * Customizable compact in-game **HUD Overlay** (**Barra**, **Mini**, **Tarjeta**, **Clásico**) with selectable metrics, position, and size presets.
  * **1-Click Mali Diagnostics** report sharing + built-in **GPU Driver Manager** (`DriverFetch`).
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
* **Bundled Mali GPU Driver (Temporary Integration for BOTW, TOTK & Super Mario Odyssey):** **MaliSX2 0.7.0 (Valhall Fix)** (`Copyright (c) 2026 ARMSX2 and bmdhacks`, **MIT License**, https://github.com/bmdhacks/malisx2) built with **Mesa** (`MIT`), patched for Valhall Native (classic Mesa Valhall compiler default + cross-subqueue barrier fix).
* **Upstream Lineage:** Fork of **Peanuts Native** (`igawa6`, GPL-3.0) and **Banana Native** (`moceure`, GPL-3.0), based on **nxnative** (`seedds`, MIT). Frame generation components from **Eden** / `lsfg-vk` (`GPL-3.0-or-later`).
* See [UPSTREAM_README.md](UPSTREAM_README.md), [android/NOTICE.md](android/NOTICE.md), and [dm/third_party/README.md](dm/third_party/README.md) for full upstream documentation and third-party licenses.
