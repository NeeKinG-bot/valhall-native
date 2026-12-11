package dev.nxnative.android;

import android.app.Activity;
import android.content.Context;
import android.text.InputType;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/**
 * Private opt-in update channel for testers. Access requires a shared tester code verified by SHA-256
 * (no plaintext passwords stored in the APK), allowing testers to pull targeted `-expN` pre-release fixes.
 */
public final class ExperimentalChannel {
    private ExperimentalChannel() {}

    private static final String PREF_ON = "exp_channel_on";
    private static final String PREF_CODE = "exp_channel_tag";

    // SHA-256 hex digests of valid uppercase tester access codes:
    // "MALI-TEST-2026" -> fee732648905d6851c8e2cde80b6668d9321a1b28e2cfb2360041235bbd40bd2
    private static final List<String> VALID_HASHES = Arrays.asList(
            "fee732648905d6851c8e2cde80b6668d9321a1b28e2cfb2360041235bbd40bd2"
    );

    public static boolean enabled(Context c) {
        return Prefs.of(c).getBoolean(PREF_ON, false);
    }

    public static void disable(Context c) {
        Prefs.of(c).edit().putBoolean(PREF_ON, false).remove(PREF_CODE).commit();
    }

    public static boolean tryUnlock(Context c, String rawCode) {
        if (rawCode == null) return false;
        String norm = rawCode.trim().toUpperCase(Locale.ROOT);
        if (norm.isEmpty()) return false;
        String hash = sha256(norm);
        if (!VALID_HASHES.contains(hash)) return false;
        Prefs.of(c).edit().putBoolean(PREF_ON, true).putString(PREF_CODE, hash.substring(0, 8)).commit();
        return true;
    }

    public static String statusSummary(Context c) {
        return enabled(c)
                ? I18n.t("Active · receiving experimental builds (-exp)", "Activo · recibe versiones experimentales (-exp)")
                : I18n.t("Off · stable releases only", "Desactivado · solo versiones estables");
    }

    public static void dialog(Activity a, Runnable onChange) {
        if (enabled(a)) {
            new dev.peanuts.ui.Sheet(a)
                    .setTitle(I18n.t("Experimental channel active", "Canal experimental activo"))
                    .setMessage(I18n.t(
                            "Your device will receive experimental builds (-exp) published to test targeted fixes.\n\nYou can switch back to stable releases here anytime.",
                            "Tu dispositivo recibirá builds experimentales (-exp) publicadas para pruebas de correcciones puntuales.\n\nSi deseas volver al canal normal, puedes desactivarlo aquí."))
                    .setPositiveButton(I18n.t("Check now", "Buscar ahora"), (d, w) -> Updater.checkNow(a))
                    .setNeutralButton(I18n.t("Disable", "Desactivar"), (d, w) -> {
                        disable(a);
                        Toast.makeText(a, I18n.t("Experimental channel disabled", "Canal experimental desactivado"), Toast.LENGTH_SHORT).show();
                        if (onChange != null) onChange.run();
                    })
                    .setNegativeButton(I18n.t("Close", "Cerrar"), null)
                    .show();
            return;
        }
        LinearLayout box = new LinearLayout(a);
        box.setOrientation(LinearLayout.VERTICAL);
        int pad = Ui.dp(a, 20);
        box.setPadding(pad, Ui.dp(a, 8), pad, 0);
        EditText input = new EditText(a);
        input.setHint(I18n.t("Tester code (e.g. MALI-TEST-2026)", "Código de tester (ej. MALI-TEST-2026)"));
        input.setSingleLine(true);
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_CHARACTERS | InputType.TYPE_TEXT_FLAG_NO_SUGGESTIONS);
        box.addView(input);

        new dev.peanuts.ui.Sheet(a)
                .setTitle(I18n.t("Experimental channel", "Canal experimental"))
                .setMessage(I18n.t(
                        "Enter your tester code to access experimental builds with targeted fixes ahead of general release.",
                        "Ingresa tu clave de tester para acceder a builds experimentales con correcciones puntuales antes de su lanzamiento general."))
                .setView(box)
                .setPositiveButton(I18n.t("Enable", "Activar"), (d, w) -> {
                    String entered = input.getText() == null ? "" : input.getText().toString();
                    if (tryUnlock(a, entered)) {
                        Toast.makeText(a, I18n.t("Experimental channel enabled. Checking builds...", "Canal experimental activado. Buscando compilaciones..."), Toast.LENGTH_LONG).show();
                        if (onChange != null) onChange.run();
                        Updater.checkNow(a);
                    } else {
                        Toast.makeText(a, I18n.t("Invalid code. Channel unchanged.", "Código inválido. Canal sin cambios."), Toast.LENGTH_LONG).show();
                    }
                })
                .setNegativeButton(I18n.t("Cancel", "Cancelar"), null)
                .show();
    }

    private static String sha256(String s) {
        try {
            byte[] dig = MessageDigest.getInstance("SHA-256").digest(s.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder(dig.length * 2);
            for (byte b : dig) sb.append(String.format(Locale.ROOT, "%02x", b & 0xff));
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            return "";
        }
    }
}
