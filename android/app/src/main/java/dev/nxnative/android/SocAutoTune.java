package dev.nxnative.android;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/**
 * Automatic SoC / GPU detection and per-chip + per-game runtime optimization presets for Mali/Immortalis devices.
 * Settings applied here act as smart defaults: explicit per-game UI choices, env.txt, and Extra environment always win.
 */
public final class SocAutoTune {
    private SocAutoTune() {}

    private static final String BOTW_TITLE_ID = "01007EF00011E000";
    private static final String BUNDLED_MALISX2_ASSET = "drivers/malisx2-0.7.0-valhall-fix.zip";
    private static final String BUNDLED_MALISX2_DIR = "MaliSX2_0.7.0_Valhall_Fix";
    private static final String BUNDLED_MALISX2_VERSION_TAG = "0.7.0+valhall-v1";

    enum Tier {
        MALI_HIGH("Mali High-End", "Mali Gama Alta"),
        MALI_MID("Mali Mid-Range", "Mali Gama Media"),
        MALI_ENTRY("Mali Entry-Level", "Mali Gama Entrada"),
        NON_MALI("Non-Mali GPU", "GPU no Mali");

        final String en, es;
        Tier(String en, String es) { this.en = en; this.es = es; }
        String label() { return I18n.t(en, es); }
    }

    static final class ChipInfo {
        final String socRaw;
        final String socName;
        final String gpuName;
        final boolean armGpu;
        final int ramMb;
        final Tier tier;

        ChipInfo(String socRaw, String socName, String gpuName, boolean armGpu, int ramMb, Tier tier) {
            this.socRaw = socRaw;
            this.socName = socName;
            this.gpuName = gpuName;
            this.armGpu = armGpu;
            this.ramMb = ramMb;
            this.tier = tier;
        }

        String displayChip() {
            StringBuilder sb = new StringBuilder();
            sb.append(!socName.isEmpty() ? socName : (!socRaw.isEmpty() ? socRaw : Build.MODEL));
            if (!gpuName.isEmpty()) sb.append(" · ").append(gpuName);
            if (ramMb > 0) {
                int gb = Math.max(1, Math.round(ramMb / 1024f));
                sb.append(" (").append(gb).append(" GB)");
            }
            return sb.toString();
        }
    }

    static final class Preset {
        final ChipInfo chip;
        final String summary;
        final List<String> envLines;

        Preset(ChipInfo chip, String summary, List<String> envLines) {
            this.chip = chip;
            this.summary = summary;
            this.envLines = envLines;
        }
    }

    private static final Map<String, String> SOC_NAMES;
    static {
        Map<String, String> m = new LinkedHashMap<>();
        m.put("MT6897", "Dimensity 8300");
        m.put("MT6899", "Dimensity 8400");
        m.put("MT6989", "Dimensity 9300");
        m.put("MT6991", "Dimensity 9400");
        m.put("MT6896", "Dimensity 8200");
        m.put("MT6895", "Dimensity 8100");
        m.put("MT6985", "Dimensity 9200");
        m.put("MT6983", "Dimensity 9000");
        m.put("MT6893", "Dimensity 1200");
        m.put("MT6891", "Dimensity 1100");
        m.put("MT6886", "Dimensity 7200");
        m.put("MT6878", "Dimensity 7300");
        m.put("MT6877", "Dimensity 900/1080");
        m.put("MT6855", "Dimensity 930/7020");
        m.put("MT6835", "Dimensity 6100+");
        m.put("MT6833", "Dimensity 700");
        m.put("MT6789", "Helio G99");
        m.put("MT6785", "Helio G90T");
        m.put("MT6781", "Helio G96");
        m.put("S5E9945", "Exynos 2400");
        m.put("S5E9935", "Exynos 2300");
        m.put("S5E9925", "Exynos 2200");
        m.put("S5E8845", "Exynos 1480");
        m.put("S5E8835", "Exynos 1380");
        m.put("S5E8825", "Exynos 1280");
        m.put("GS201", "Google Tensor G2");
        m.put("ZUMA", "Google Tensor G3");
        m.put("ZUMAPRO", "Google Tensor G4");
        SOC_NAMES = Collections.unmodifiableMap(m);
    }

    static ChipInfo detect(Context c) {
        String raw = "";
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && Build.SOC_MODEL != null && !Build.SOC_MODEL.isEmpty()
                && !"unknown".equalsIgnoreCase(Build.SOC_MODEL)) {
            raw = Build.SOC_MODEL.trim();
        } else if (Build.HARDWARE != null && !Build.HARDWARE.isEmpty() && !"unknown".equalsIgnoreCase(Build.HARDWARE)) {
            raw = Build.HARDWARE.trim();
        } else if (Build.BOARD != null) {
            raw = Build.BOARD.trim();
        }
        String key = raw.toUpperCase(Locale.ROOT);
        String socName = SOC_NAMES.getOrDefault(key, "");
        if (socName.isEmpty() && Build.SOC_MANUFACTURER != null && !Build.SOC_MANUFACTURER.isEmpty()
                && !"unknown".equalsIgnoreCase(Build.SOC_MANUFACTURER) && !raw.isEmpty()) {
            socName = Build.SOC_MANUFACTURER.trim() + " " + raw;
        }

        Map<String, String> facts = Prefs.facts(c, Recommend.SYSTEM);
        String gpuName = facts != null ? facts.getOrDefault("gpu.name", "").trim() : "";
        boolean armGpu = (facts != null && dev.peanuts.ui.MaliDriver.arm(facts))
                || isKnownMaliSoc(key)
                || gpuName.toLowerCase(Locale.ROOT).contains("mali")
                || gpuName.toLowerCase(Locale.ROOT).contains("immortalis")
                || gpuName.toLowerCase(Locale.ROOT).contains("panvk");

        int ramMb = totalRamMb(c);
        Tier tier = classify(key, gpuName, armGpu);
        return new ChipInfo(raw, socName, gpuName, armGpu, ramMb, tier);
    }

    private static boolean isKnownMaliSoc(String k) {
        return k.startsWith("MT68") || k.startsWith("MT69") || k.startsWith("MT678")
                || k.equals("S5E8835") || k.equals("S5E8825") || k.equals("GS201") || k.equals("ZUMA") || k.equals("ZUMAPRO");
    }

    private static Tier classify(String socKey, String gpuName, boolean armGpu) {
        if (!armGpu) return Tier.NON_MALI;
        String g = gpuName.toUpperCase(Locale.ROOT);
        if (socKey.equals("MT6897") || socKey.equals("MT6899") || socKey.equals("MT6989") || socKey.equals("MT6991")
                || socKey.equals("MT6896") || socKey.equals("MT6985") || socKey.equals("MT6983")
                || socKey.equals("ZUMA") || socKey.equals("ZUMAPRO")
                || g.contains("IMMORTALIS") || g.contains("G720") || g.contains("G715") || g.contains("G710") || g.contains("G615")) {
            return Tier.MALI_HIGH;
        }
        if (socKey.equals("MT6895") || socKey.equals("MT6893") || socKey.equals("MT6891") || socKey.equals("MT6886")
                || socKey.equals("MT6878") || socKey.equals("MT6877") || socKey.equals("S5E8835") || socKey.equals("S5E8825")
                || socKey.equals("GS201")
                || g.contains("G610") || g.contains("G68") || g.contains("G78") || g.contains("G77")) {
            return Tier.MALI_MID;
        }
        if (socKey.equals("MT6789") || socKey.equals("MT6785") || socKey.equals("MT6781") || socKey.equals("MT6833")
                || socKey.equals("MT6835") || g.contains("G57") || g.contains("G52")) {
            return Tier.MALI_ENTRY;
        }
        return Tier.MALI_MID;
    }

    private static int totalRamMb(Context c) {
        try {
            ActivityManager am = (ActivityManager) c.getSystemService(Context.ACTIVITY_SERVICE);
            if (am == null) return 0;
            ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
            am.getMemoryInfo(mi);
            return (int) (mi.totalMem / (1024L * 1024L));
        } catch (RuntimeException e) {
            return 0;
        }
    }

    /**
     * MaliSX2 v0.7.0 supports Mali Valhall / 5th-Gen CSF (v10/v11/v12: G310/G510/G610/G710, G615/G715, G620/G720).
     * Arch 13+ (G725/G925) and Arch 6 (G71/G72) are excluded so we never force an incompatible driver.
     */
    static boolean isMaliSx2CsfGpu(ChipInfo chip) {
        if (chip == null || !chip.armGpu) return false;
        String g = chip.gpuName.toUpperCase(Locale.ROOT);
        if (g.contains("G925") || g.contains("G725") || g.contains("G71 ") || g.endsWith("G71")
                || g.contains("G72 ") || g.endsWith("G72")) {
            return false;
        }
        if (g.contains("G720") || g.contains("G620") || g.contains("G715") || g.contains("G615")
                || g.contains("G710") || g.contains("G610") || g.contains("G510") || g.contains("G310")) {
            return true;
        }
        String k = chip.socRaw.toUpperCase(Locale.ROOT);
        return k.equals("MT6897") || k.equals("MT6899") || k.equals("MT6989") || k.equals("MT6896")
                || k.equals("MT6895") || k.equals("MT6985") || k.equals("MT6983")
                || k.equals("ZUMA") || k.equals("ZUMAPRO");
    }

    private static boolean shouldUseBundledMaliSx2(Context c, String titleId, ChipInfo chip) {
        if (!BOTW_TITLE_ID.equals(titleId) || !isMaliSx2CsfGpu(chip)) return false;
        // Respect any explicit per-game or global driver selection (including explicit "System").
        return GpuDriver.choice(c, titleId) == null && GpuDriver.selected(c) == null;
    }

    static synchronized File ensureBundledMaliSx2(Context c) {
        File root = GpuDriver.root(c);
        File target = new File(root, BUNDLED_MALISX2_DIR);
        File meta = new File(target, "meta.json");
        File so = new File(target, "libvulkan_malisx2.so");
        if (meta.isFile() && so.isFile() && so.length() > 0) {
            try {
                String txt = new String(Files.readAllBytes(meta.toPath()), StandardCharsets.UTF_8);
                if (txt.contains(BUNDLED_MALISX2_VERSION_TAG)) return target;
            } catch (IOException | SecurityException ignored) {
            }
        }
        if (!root.isDirectory() && !root.mkdirs()) return null;
        File tmp = new File(root, ".tmp-" + BUNDLED_MALISX2_DIR);
        DriverZip.deleteTree(tmp);
        if (!tmp.mkdirs()) return null;
        try (InputStream raw = c.getAssets().open(BUNDLED_MALISX2_ASSET);
             ZipInputStream zin = new ZipInputStream(raw)) {
            byte[] buf = new byte[32768];
            ZipEntry e;
            while ((e = zin.getNextEntry()) != null) {
                if (e.isDirectory()) continue;
                String name = new File(e.getName().replace('\\', '/')).getName();
                if (name.isEmpty() || name.startsWith(".")) continue;
                File out = new File(tmp, name);
                try (FileOutputStream fout = new FileOutputStream(out)) {
                    int n;
                    while ((n = zin.read(buf)) > 0) fout.write(buf, 0, n);
                }
                out.setReadable(true, false);
                if (name.endsWith(".so")) out.setExecutable(true, false);
            }
            File tmpMeta = new File(tmp, "meta.json");
            File tmpSo = new File(tmp, "libvulkan_malisx2.so");
            if (!tmpMeta.isFile() || !tmpSo.isFile() || tmpSo.length() == 0) {
                DriverZip.deleteTree(tmp);
                return null;
            }
            tmp.setReadable(true, false);
            tmp.setExecutable(true, false);
            DriverZip.deleteTree(target);
            if (!tmp.renameTo(target)) {
                DriverZip.deleteTree(tmp);
                return null;
            }
            return target;
        } catch (IOException | SecurityException e) {
            DriverZip.deleteTree(tmp);
            return null;
        }
    }

    static Preset forGame(Context c, String titleId) {
        ChipInfo chip = detect(c);
        List<String> lines = new ArrayList<>();
        if (chip.tier == Tier.NON_MALI) {
            return new Preset(chip, I18n.t("No Mali-specific tweaks for this GPU", "Sin ajustes específicos de Mali para esta GPU"), lines);
        }

        lines.add("DM_VK_TEX_MEMO_WAYS=4");
        lines.add("DM_VK_MALI_LOAD_DC=1");
        if (chip.tier == Tier.MALI_HIGH) {
            lines.add("DM_VK_COMPILER_BG_CORES=1");
            lines.add("DM_VK_ADPF_CAP_PCT=50");
        } else if (chip.tier == Tier.MALI_MID) {
            lines.add("DM_VK_COMPILER_BG_CORES=1");
            lines.add("DM_VK_ADPF_CAP_PCT=60");
            if (chip.ramMb > 0 && chip.ramMb <= 6500) {
                lines.add("DM_MEM_FILEBACK=1");
                lines.add("DM_MEM_FILEBACK_KINDS=shader,texture");
            }
        } else {
            lines.add("DM_VK_COMPILER_BG_CORES=2");
            lines.add("DM_VK_ADPF_CAP_PCT=70");
            if (chip.ramMb > 0 && chip.ramMb <= 6500) {
                lines.add("DM_MEM_FILEBACK=1");
                lines.add("DM_MEM_FILEBACK_KINDS=shader,texture");
            }
        }

        String id = titleId == null ? "" : titleId.trim().toUpperCase(Locale.ROOT);
        String summary;
        String tierLabel = chip.tier.label();
        if (BOTW_TITLE_ID.equals(id)) {
            if (!Prefs.chosenFpsCap(c, id)) lines.add("DM_FPS_LIMIT=30");
            if (shouldUseBundledMaliSx2(c, id, chip)) {
                summary = "BOTW (" + tierLabel + "): 30 fps · " + I18n.t(
                        "MaliSX2 0.7.0 driver (Valhall Fix, credits ARMSX2/bmdhacks) + TBDR Load-DC + 4-way Memo",
                        "Driver MaliSX2 0.7.0 (Valhall Fix, créditos ARMSX2/bmdhacks) + TBDR Load-DC + Memo 4 vías");
            } else {
                summary = "BOTW (" + tierLabel + "): 30 fps · " + I18n.t("TBDR Load-DC + 4-way Memo + Background Compile", "TBDR Load-DC + Memo 4 vías + Compilación en segundo plano");
            }
        } else if ("0100F2C0115B6000".equals(id)) {
            if (!Prefs.chosenFpsCap(c, id)) lines.add("DM_FPS_LIMIT=30");
            summary = "TOTK (" + tierLabel + "): 30 fps · " + I18n.t("TBDR Load-DC + 4-way Memo + Background Compile", "TBDR Load-DC + Memo 4 vías + Compilación en segundo plano");
        } else if ("0100F9F00C696000".equals(id)) {
            lines.add("DM_AUDREN_WAIT=0");
            lines.add("PN_AUDIO_FOLLOW=0");
            if (!Prefs.chosenFpsCap(c, id)) lines.add("DM_FPS_LIMIT=30");
            summary = "CTR Nitro-Fueled (" + tierLabel + "): 30 fps · " + I18n.t("Smooth Audio (DM_AUDREN_WAIT=0 + PN_AUDIO_FOLLOW=0)", "Audio sin cortes (DM_AUDREN_WAIT=0 + PN_AUDIO_FOLLOW=0)");
        } else if ("01007300020FA000".equals(id) || "01007820196A6000".equals(id) || "01004A4010FEA000".equals(id)) {
            lines.add("DM_VK_ASTC_UNORM8=1");
            summary = "Bayonetta (" + tierLabel + "): " + I18n.t("ASTC UNORM8 + Async Compile + TBDR", "ASTC UNORM8 + Compilación asíncrona + TBDR");
        } else if ("0100000000010000".equals(id)) {
            summary = "Super Mario Odyssey (" + tierLabel + "): " + I18n.t("4-way Memo + TBDR Load-DC + Background Compile", "Memo 4 vías + TBDR Load-DC + Compilación en segundo plano");
        } else if ("0100152000022000".equals(id)) {
            summary = "Mario Kart 8 Deluxe (" + tierLabel + "): " + I18n.t("4-way Memo + TBDR Load-DC + Background Compile", "Memo 4 vías + TBDR Load-DC + Compilación en segundo plano");
        } else {
            summary = I18n.t("Auto profile", "Perfil automático") + " (" + tierLabel + "): " + I18n.t("TBDR Load-DC + 4-way Memo + Background Compile", "TBDR Load-DC + Memo 4 vías + Compilación en segundo plano");
        }
        return new Preset(chip, summary, Collections.unmodifiableList(lines));
    }

    private static boolean hasKey(List<String> env, String key) {
        String prefix = key + "=";
        for (String kv : env) {
            if (kv.startsWith(prefix)) return true;
        }
        return false;
    }

    static String applyEnv(Context c, String titleId, List<String> env) {
        if (!Prefs.autoTune(c)) return "[nxlaunch] auto-tune: off (disabled in Settings)";
        Preset p = forGame(c, titleId);
        if (p.envLines.isEmpty()) {
            return "[nxlaunch] auto-tune: skipped (" + p.chip.displayChip() + ", " + p.chip.tier.en + ")";
        }
        List<String> added = new ArrayList<>();
        String id = titleId == null ? "" : titleId.trim().toUpperCase(Locale.ROOT);
        if (shouldUseBundledMaliSx2(c, id, p.chip) && !hasKey(env, "DM_VK_DRIVER")) {
            File drvDir = ensureBundledMaliSx2(c);
            if (drvDir != null) {
                String kv = "DM_VK_DRIVER=" + drvDir.getPath();
                env.add(kv);
                added.add(kv);
            }
        }
        for (String kv : p.envLines) {
            int eq = kv.indexOf('=');
            if (eq <= 0) continue;
            String k = kv.substring(0, eq);
            if (!hasKey(env, k)) {
                env.add(kv);
                added.add(kv);
            }
        }
        return "[nxlaunch] auto-tune: " + p.chip.displayChip() + " [" + p.chip.tier.en + "] · "
                + p.summary + " · applied=[" + String.join(", ", added) + "]";
    }

    static String activeBundledDriverLabel(Context c, String titleId) {
        if (!Prefs.autoTune(c)) return null;
        String id = titleId == null ? "" : titleId.trim().toUpperCase(Locale.ROOT);
        return shouldUseBundledMaliSx2(c, id, detect(c)) ? "MaliSX2 0.7.0 (Valhall Fix)" : null;
    }

    static String toastText(Context c, String titleId) {
        if (!Prefs.autoTune(c)) return null;
        Preset p = forGame(c, titleId);
        if (p.envLines.isEmpty()) return null;
        return I18n.t("Optimal profile applied (", "Perfil óptimo aplicado (") + p.chip.displayChip() + "): " + p.summary;
    }

    static String settingsSummary(Context c) {
        ChipInfo chip = detect(c);
        if (!Prefs.autoTune(c)) return I18n.t("Off · using manual settings (", "Desactivado · usa ajustes manuales (") + chip.displayChip() + ")";
        return I18n.t("Active · ", "Activo · ") + chip.displayChip() + " (" + chip.tier.label() + ")";
    }

    static String cardTitle() {
        return I18n.t("Detected Auto-Profile", "Perfil automático detectado");
    }

    static String cardBody(Context c, String titleId) {
        if (!Prefs.autoTune(c)) return null;
        Preset p = forGame(c, titleId);
        if (p.envLines.isEmpty()) return null;
        return "Chip: " + p.chip.displayChip() + " (" + p.chip.tier.label() + ")\n"
                + p.summary + "\n"
                + I18n.t("Your manual settings and env.txt always take priority.", "Tus ajustes manuales y env.txt siempre tienen prioridad.");
    }

    public static String chipBadge(Context c) {
        if (!Prefs.autoTune(c)) return null;
        ChipInfo chip = detect(c);
        if (chip.tier == Tier.NON_MALI) return null;
        String name = !chip.socName.isEmpty() ? chip.socName : (!chip.socRaw.isEmpty() ? chip.socRaw : chip.gpuName);
        return name.isEmpty() ? chip.tier.label() : name + " · Auto-Opt";
    }
}
