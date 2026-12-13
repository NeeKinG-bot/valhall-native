# Valhall Native — Mali Compatibility List

> 🔍 **Interactive Search & GPU Filter:** [**Open Valhall Native Compatibility Explorer**](https://neeking-bot.github.io/valhall-native/) (filter by your Mali/Immortalis GPU, device, or game).

Community-verified compatibility reports for **Valhall Native** on ARM Mali & Immortalis GPUs.

> **Note:** Valhall Native supports the ~259 games from the upstream Peanuts Native catalog. Only games with **verified test reports or logs** are listed below — the rest are currently untested on Mali.  
> Want to add a report? Share your `.log` and device/GPU details in our [Telegram group](https://t.me/+jS8vV39n1oU5YzQx) or [GitHub Issues](https://github.com/NeeKinG-bot/valhall-native/issues).

## Status Legend
- 🟢 **Playable:** Runs well with playable frame rates and no major blockers.
- 🟡 **Playable (with caveats):** Runs, but has low FPS on weaker GPUs, audio/stutter quirks, or graphical glitches.
- 🔴 **Issues / Crash:** Crashes, black screen, or severe slowdown under investigation.

---

## Tested Games

| Game | Title ID | Status | GPU / Device | Driver | FPS | Notes |
|---|---|---|---|---|---|---|
| **Zelda: Breath of the Wild** | `01007EF00011E000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 · RG557) | MaliSX2 (Valhall Fix, auto) | ~29–30 FPS | Smooth at 720p handheld (`DM_OPMODE=0`). |
| **Zelda: Tears of the Kingdom** | `0100F2C0115B6000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 · RG557) | MaliSX2 (Valhall Fix, auto) | ~25–30 FPS | Valhall Fix resolves black eyes, water & torch glitches. |
| **Zelda: Echoes of Wisdom** | `01008CF01BAAC000` | 🟢 Playable | ARM Mali (Valhall / 5th-Gen) | MaliSX2 (Valhall Fix v3, auto in v2.0.1) | Playable | Avoids System driver crash and temple-exit black screen. |
| **Super Mario Odyssey** | `0100000000010000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 · RG557) | MaliSX2 (Valhall Fix, auto) | ~60 FPS (Turbo) | Smooth 60 FPS in Turbo mode with Valhall Fix. |
| **Super Mario Odyssey** | `0100000000010000` | 🟢 Playable | Mali-G720 MC7 (Dimensity 8400 · POCO X7 Pro) | MaliSX2 (Valhall Fix, auto) | 30–45 FPS (up to 59) | GPU-bound in heavy areas; v2.0.1 improves shader pacing. |
| **Super Mario Odyssey** | `0100000000010000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8350 · Pova 7 Ultra) | MaliSX2 (Valhall Fix, auto) | ~40 FPS | Use 30 FPS cap for steady pacing or 0.75x for higher FPS. |
| **Super Mario Odyssey** | `0100000000010000` | 🟡 Slow | Mali-G68 MP5 (Exynos 1380 · Tab S9 FE) | System / MaliSX2 | 14–20 FPS | GPU-bound on 5-core Mali-G68; keep 1x resolution & 30 FPS cap. |
| **Mario Kart 8 Deluxe** | `0100152000022000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8350 · Xiaomi 14T) | System driver | ~42–45+ FPS | v2.0.1 raises learned view format table to 256 pairs. |
| **Burnout Paradise Remastered** | `0100DBF01000A000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8350 · Xiaomi 14T) | System driver | 60 FPS | On v2.0.0/v2.0.1, set a profile picture in Settings › Users to avoid post-intro crash. |
| **Crash Bandicoot 4** | `010076F0049A2000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 · Pova 7 Ultra) | MaliSX2 (Valhall Fix) | 50–56 FPS | Use 30 FPS cap for steady frame pacing or 0.75x. |
| **Fire Emblem: Three Houses** | `010055D009F78000` | 🟢 Playable | Mali-G720 MC7 (Dimensity 8400 · POCO X7 Pro) | System driver | 30 FPS | Stable 30 FPS in-game; longer initial load time under investigation. |
| **The Witcher 3: Wild Hunt — Complete Edition** | `01003D100E9C6000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8350 · OnePlus Nord CE 5) | MaliSX2 0.7.0 (Valhall Fix v3) | 30 FPS (22–26 combat) | Playable capped at 30 FPS (SGSR 1, 8 GB RAM); drops to 22–26 FPS in combat. Reaches 42–44 °C after 30 min (cooler recommended). v1/v2 drivers also work. |
| **Crash Team Racing Nitro-Fueled** | `0100F9F00C696000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8350 · OnePlus Nord CE 5) | MaliSX2 0.7.0 (Valhall Fix) | Stable 60 FPS | Stable 60 FPS (8 GB RAM). In v2.0.1, notifications or screen recording during gameplay can cause audio glitches and FPS drops — audio fix coming in v2.1.0. |
| **Pokémon: Let's Go, Pikachu!** | `010003F003A34000` | 🟡 Caveats | Mali-G615 MC2 (2-core · vivo I2507) | MaliSX2 (Valhall Fix) | ~30 FPS | Audio can crackle on 2-core GPU; set 30 FPS cap & `PN_AUDIO_FOLLOW=0` if needed. |
| **Metroid Prime Remastered** | `010012101468C000` | 🟡 Glitches | Mali-G615 MC6 (Dimensity 8350 · Pova 7 Ultra) | System / MaliSX2 | 60 FPS | World/model textures render black (`transform_feedback` & pool aliasing pending). |
| **Xenoblade Chronicles 3** | `010074F013262000` | 🟡 Caveats | Mali-G720 MC7 (Dimensity 8400 Ultra · POCO X7 Pro) | Faux123 2.0 | Low FPS | Faux123 2.0 fixes invisible characters across the Xenoblade series, but performance is still low. |
| **Trails in the Sky 1st Chapter** | `01002C9022770000` | 🔴 Slowdown | Mali-G720 MC7 (Dimensity 8400 · POCO X7 Pro) | System driver | 4 FPS (v2.0.0) | Ran 27–30 FPS on v1.1.0; CPU texture re-upload spike on v2.0.0 under investigation. |
| **Digimon Story: Time Stranger** | `010062E01FE0C000` | 🔴 Issues | Immortalis-G925 (Dimensity 9500s · Poco X8 Pro Max) | System / MaliSX2 | 10–19 FPS (PanVK) | System driver crashes (`SIGSEGV`); investigating G925 log on v2.0.1. |
