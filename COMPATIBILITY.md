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
| **The Legend of Zelda: Breath of the Wild** | `01007EF00011E000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 · Anbernic RG557) | MaliSX2 0.7.0 (Valhall Fix) | ~29-30 FPS | Stable 30 FPS at 720p handheld (DM_OPMODE=0); reaches ~60 FPS with ZeroFG 2x in v2.1.0 (pair with Bilinear for lower thermals). |
| **The Legend of Zelda: Breath of the Wild** | `01007EF00011E000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 Ultra · POCO X6 Pro) | MaliSX2 0.7.0 (Valhall Fix v4, auto) | 20 FPS (40 FPS ZeroFG) | Runs around 20 FPS native and reaches 40 FPS with ZeroFG with low perceived latency on 12 GB RAM (Telegram report by AzUcA). |
| **The Legend of Zelda: Breath of the Wild** | `01007EF00011E000` | 🟢 Playable | Mali-G720 MC8 (Dimensity 8500 · POCO X8 Pro) | MaliSX2 0.7.0 (Valhall Fix v4) | 20 → 40 FPS (ZeroFG) | 1x 720p SGSR, 8 GB RAM, 30°C; reaches 40 FPS with Frame Generation (Telegram report by 戦 S D 么 V I T T). |
| **The Legend of Zelda: Tears of the Kingdom** | `0100F2C0115B6000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 · Anbernic RG557) | MaliSX2 0.7.0 (Valhall Fix) | ~25-30 FPS | Valhall Fix resolves black eyes, water and torch glitches. |
| **The Legend of Zelda: Tears of the Kingdom** | `0100F2C0115B6000` | 🔴 Issues | Immortalis-G925 (Dimensity 9500s · Poco X8 Pro Max) | System driver | Freezes | Freezes/crashes with System driver (GROUP_ERROR_FATAL); awaiting MaliSX2/PanVK test. |
| **The Legend of Zelda: Echoes of Wisdom** | `01008CF01BAAC000` | 🟢 Playable | Mali-G720 MC7 (Dimensity 8400 Ultra · POCO X7 Pro / Mali Valhall+) | MaliSX2 0.7.0 (Valhall Fix v4, auto) | ~25-30 FPS | Auto-enabled; avoids System driver crash and temple-exit black screen. |
| **Super Mario Odyssey** | `0100000000010000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 · Anbernic RG557) | MaliSX2 0.7.0 (Valhall Fix) | ~60 FPS (Turbo) | Reaches 60 FPS in Turbo mode with Valhall Fix. |
| **Super Mario Odyssey** | `0100000000010000` | 🟢 Playable | Mali-G720 MC7 (Dimensity 8400 Ultra · POCO X7 Pro) | MaliSX2 0.7.0 (Valhall Fix) | 30-45 FPS (up to 59) | GPU-bound in heavy areas; v2.0.1 improves shader pacing. |
| **Super Mario Odyssey** | `0100000000010000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8350 · Pova 7 Ultra) | MaliSX2 0.7.0 (Valhall Fix) | ~40 FPS | Use 30 FPS cap for steady pacing or 0.75x for higher FPS. |
| **Super Mario Odyssey** | `0100000000010000` | 🟡 Caveats | Mali-G68 MP5 (Exynos 1380 · Galaxy Tab S9 FE) | System / MaliSX2 | 14-20 FPS | GPU-bound on 5-core Mali-G68; keep 1x resolution and 30 FPS cap. |
| **Metroid Prime Remastered** | `010012101468C000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 · Anbernic RG557) | MaliSX2 0.7.0 (Valhall Fix v4, auto) | 58-60 FPS | Fixed in v2.1.0 (vs-to-cs, 3D Z-slabs, BC6H decode) with auto MaliSX2. |
| **Metroid Prime Remastered** | `010012101468C000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8350 · Pova 7 Ultra) | MaliSX2 0.7.0 (Valhall Fix v4, auto) | 60 FPS | Black textures fixed in v2.1.0 (was broken on v2.0.x). |
| **Metroid Prime Remastered** | `010012101468C000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 Ultra · POCO X6 Pro) | MaliSX2 0.7.0 (Valhall Fix v4, auto) | 40-60 FPS | Very playable at 40-60 FPS on 12 GB RAM (Telegram report by AzUcA). |
| **Mario Kart 8 Deluxe** | `0100152000022000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8350 · Xiaomi 14T) | System driver | ~42-45+ FPS | v2.0.1 raises learned view format table to 256 pairs. |
| **Mario Kart 8 Deluxe** | `0100152000022000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 · Anbernic RG557) | System / MaliSX2 | ~50-60 FPS | Playable in handheld mode with Valhall Auto-Tune. |
| **Crash Team Racing Nitro-Fueled** | `0100F9F00C696000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 · Anbernic RG557) | MaliSX2 0.7.0 (Valhall Fix v4) | 30 FPS | 0 audio dropouts in v2.1.0 (audio thread priority fix). |
| **Crash Team Racing Nitro-Fueled** | `0100F9F00C696000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8350 · OnePlus Nord CE 5) | MaliSX2 0.7.0 (Valhall Fix v4) | 60 FPS | Tested on v2.1.0 (Telegram): Stable capped 60 FPS (auto). Audio glitch on race transition resolved. Runs perfectly without screen recording (recording can cause audio crackle due to 8 GB RAM limit). |
| **Burnout Paradise Remastered** | `0100DBF01000A000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8350 · Xiaomi 14T) | System driver | 60 FPS | Set a user profile picture in Settings > Users on v2.0.0/v2.0.1. |
| **Crash Bandicoot 4: It's About Time** | `010073401175E000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 · Pova 7 Ultra) | MaliSX2 0.7.0 (Valhall Fix) | 50-56 FPS | Set 30 FPS cap for steady pacing or 0.75x. |
| **Crash Bandicoot 4: It's About Time** | `010073401175E000` | 🟡 Caveats | Mali-G720 MC7 (Dimensity 8400 Ultra · POCO X7 Pro) | MaliSX2 0.7.0 (Valhall Fix) | 2-15 | Low frame rate (2-15 FPS) in gameplay on Mali-G720 MC7 (community report #37). |
| **The Witcher 3: Wild Hunt — Complete Edition** | `01003D100E9C6000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8350 · OnePlus Nord CE 5) | MaliSX2 0.7.0 (Valhall Fix v3) | 30 FPS (22-26 combat) | Playable capped at 30 FPS (SGSR 1, 8 GB RAM); drops to 22-26 FPS in combat. Reaches 42-44 °C after 30 min (cooler recommended). v1/v2 drivers also work. |
| **Fire Emblem: Three Houses** | `010055D009F78000` | 🟢 Playable | Mali-G720 MC7 (Dimensity 8400 Ultra · POCO X7 Pro) | System driver | 30 FPS | Stable 30 FPS in-game; longer initial load times. |
| **Super Mario 3D World + Bowser's Fury** | `010028600EBDA000` | 🟢 Playable | Mali-G720 MC7 (Dimensity 8400 Ultra · POCO X7 Pro) | System | 60 FPS | Tested on v2.0.0 (Telegram): Stable 60 FPS on System driver. Minor shadow striping (shadow acne) on question/brick blocks depending on camera distance. |
| **Super Mario 3D World + Bowser's Fury** | `010028600EBDA000` | 🟢 Playable | Immortalis-G925 MC12 (Dimensity 9400 · Xiaomi 15T Pro) | System driver | 60 | Solid 60 FPS on stock System driver with low power draw (~3.1-3.9 W docked; community report #26). |
| **Super Mario 3D World + Bowser's Fury** | `010028600EBDA000` | 🟢 Playable | Mali-G720 MC8 (Dimensity 8500 · POCO X8 Pro) | MaliSX2 0.7.0 (Valhall Fix v4) | 60 FPS | Locked 60 FPS at 1x 720p SGSR on 8 GB RAM, 37°C (Telegram report by 戦 S D 么 V I T T). |
| **Ori and the Will of the Wisps** | `01008DD013200000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8350 · OnePlus Nord CE 5) | MaliSX2 0.7.0 (Valhall Fix v4) | 50-60 FPS | Tested on v2.1.0 (Telegram): Runs exceptionally well at 50-60 FPS with MaliSX2 Fix v4 (smoother from second launch once shaders warm up; alternative drivers had texture issues). |
| **Rhythm Heaven Groove** | `0100D9F01D474000` | 🟢 Playable | Mali-G57 (Unisoc T820 · Anbernic RG556) | MaliSX2 0.7.0 (Valhall Fix) | 60 | Runs at 60 FPS with MaliSX2 Valhall Fix (community report #32). |
| **Bayonetta** | `010076F0049A2000` | 🟢 Playable | Mali-G720 MC8 (Dimensity 8500 · POCO X8 Pro) | PanVK faux123 universal v2.0.0 | 60 FPS | 60 FPS at 1x 1080p SGSR on 8 GB RAM, 33°C; PanVK fixes the cut text/subtitles bug seen on MaliSX2 (Telegram report by 戦 S D 么 V I T T). |
| **Bayonetta** | `010076F0049A2000` | 🟡 Caveats | Mali-G615 MC6 (Dimensity 8300 · POCO X6 Pro) | MaliSX2 0.7.0 (Valhall Fix) | ~56 FPS | Smooth 3D graphics (~56 FPS), but subtitles and item descriptions are horizontally clipped; System driver does not boot. |
| **DRAGON BALL: Sparking! ZERO** | `010035F022078000` | 🟢 Playable | Mali-G720 MC8 (Dimensity 8500 · POCO X8 Pro) | MaliSX2 0.7.1 (11f03ca291) | 30 FPS | 1x 720p SGSR, 8 GB RAM, 30°C; playable at 30 FPS in battle (Telegram report by 戦 S D 么 V I T T). |
| **DRAGON BALL: Sparking! ZERO** | `010035F022078000` | 🔴 Issues | Mali-G77 (Dimensity 1200 · Xiaomi 11T) | PanVK | 9-15 FPS (PanVK) | System driver only exposes Vulkan 1.1 (1.3 required); MaliSX2 shows black screen on Valhall G77; PanVK renders at 9-15 FPS. |
| **Bluey: The Videogame** | `01008C2019598000` | 🟢 Playable | Mali-G615 MC6 (Dimensity 8300 Ultra · POCO X6 Pro) | System / MaliSX2 (default) | 30 FPS | Runs steadily at 30 FPS on 12 GB RAM (Telegram report by AzUcA). |
| **Super Mario Bros. Wonder** | `010015100B514000` | 🟢 Playable | Mali-G720 MC8 (Dimensity 8500 · POCO X8 Pro) | MaliSX2 0.7.0 (Valhall Fix v4) | 30 → 60 FPS (ZeroFG) | 1x 1080p SGSR, 8 GB RAM, 36°C; smooth 30 → 60 FPS with Frame Generation (Telegram report by 戦 S D 么 V I T T). |
| **Super Mario Bros. Wonder** | `010015100B514000` | 🟡 Caveats | Mali-G77 MC9 (Dimensity 1100 · POCO X3 GT) | PanVK faux123 v2.1.0 | ~22 avg (30 → 60 FPS FG) | 1x 720p SGSR, 8 GB RAM, 36°C; unstable (~22 FPS average with stutters during shader compilation; Telegram report by M Mh). |
| **Hollow Knight** | `0100633007D48000` | 🟢 Playable | Mali-G720 MC8 (Dimensity 8500 · POCO X8 Pro) | MaliSX2 0.7.1 (11f03ca291) | 120 FPS | 120 FPS at 1.25x 1080p SGSR on 8 GB RAM, 36°C (Telegram report by 戦 S D 么 V I T T). |
| **DRAGON BALL Z: KAKAROT + A NEW POWER AWAKENS SET** | `010051C0134F8000` | 🟢 Playable | Mali-G720 MC8 (Dimensity 8500 · POCO X8 Pro) | MaliSX2 0.7.1 (11f03ca291) | 30 → 40-60 FPS (ZeroFG) | 1x 720p SGSR, 8 GB RAM, 38°C; runs at 30 FPS native and 40-60 FPS with Frame Generation (Telegram report by 戦 S D 么 V I T T). |
| **Hollow Knight: Silksong** | `010013C00E930000` | 🟢 Playable | Mali-G720 MC8 (Dimensity 8500 · POCO X8 Pro) | MaliSX2 0.7.2 (1a8e3cbe73) | 120 FPS | 120 FPS at 1.25x 1080p SGSR on 8 GB RAM, 43°C right after shader compilation (Telegram report by 戦 S D 么 V I T T). |
| **Pokémon: Let's Go, Pikachu!** | `010003F003A34000` | 🟡 Caveats | Mali-G615 MC2 (Mali 2-core · vivo I2507) | MaliSX2 0.7.0 (Valhall Fix) | ~30 FPS | Set 30 FPS cap and PN_AUDIO_FOLLOW=0 if audio crackles. |
| **Xenoblade Chronicles: Definitive Edition** | `0100FF500E34A000` | 🟡 Caveats | Mali-G610 MC6 (Dimensity 8200 · Xiaomi 13T) | PanVK / MaliSX2 | 17-29 FPS (PanVK) | Characters are invisible on MaliSX2 (lacks transform_feedback); visible on PanVK at ~17-29 FPS. |
| **Xenoblade Chronicles 3** | `010074F013262000` | 🟡 Caveats | Mali-G720 MC7 (Dimensity 8400 Ultra · POCO X7 Pro) | Faux123 2.0 | Low FPS | Faux123 2.0 fixes invisible characters across the Xenoblade series, but performance is still low. |
| **Trails in the Sky 1st Chapter** | `01002C9022770000` | 🔴 Issues | Mali-G720 MC7 (Dimensity 8400 Ultra · POCO X7 Pro) | System driver | 4 FPS (v2.0.0) | Ran 27-30 FPS on v1.1.0; CPU texture band optimization (upload_bands_gw) included in v2.1.0 (awaiting user re-test). |
| **Digimon Story: Time Stranger** | `010062E01FE0C000` | 🔴 Issues | Immortalis-G925 (Dimensity 9500s · Poco X8 Pro Max) | System / MaliSX2 | 10-19 FPS (PanVK) | System driver crashes (SIGSEGV); investigating G925 log on v2.0.1. |
| **Pokémon Violet** | `01008F6008C5E000` | 🔴 Issues | Mali-G720 MC7 (Dimensity 8400 Ultra · POCO X7 Pro) | System / MaliSX2 0.7.0 | N/A | Tested on v2.0.0 (Telegram): System shows characters as black silhouettes; MaliSX2 0.7.0 shows severe vertical stretched textures in character customization. Needs re-test on v2.1.0 + MaliSX2 v4. |
| **Pokémon Legends: Arceus** | `01001F5010DFA000` | 🔴 Issues | Mali-G720 MC7 (Dimensity 8400 Ultra · POCO X7 Pro) | System / MaliSX2 0.7.0 | 10-15 FPS | Tested on v2.0.0 (Telegram): ~10-15 FPS on System; player character invisible and graphical glitches on MaliSX2. Needs re-test on v2.1.0 + log. |
| **Batman: Arkham Knight** | `0100ACD0163D0000` | 🔴 Issues | Mali-G615 MC6 (Dimensity 8350 · OnePlus Nord CE 5) | MaliSX2 0.7.0 (Valhall Fix v4) | 10-25 FPS | Tested on v2.1.0 (Telegram): Unplayable gameplay at 10-25 FPS with glitched in-game text on 8 GB RAM; cutscenes run at 30 FPS. |
| **Europa** | `0100C8E01DD16000` | 🔴 Issues | Mali-G615 MC6 (Dimensity 8300 Ultra · POCO X6 Pro) | System / MaliSX2 (default) | 15-30 FPS | Very unstable frame rate (15-30 FPS) on 12 GB RAM; not recommended yet (Telegram report by AzUcA). |
