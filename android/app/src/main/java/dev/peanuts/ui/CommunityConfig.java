package dev.peanuts.ui;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

import dev.nxnative.android.I18n;

/**
 * Community & voluntary support endpoints (100% open-source GPLv3, zero paywalls).
 * Update REPO_URL / RELEASES_URL / ISSUES_URL once your GitHub repository is live.
 */
final class CommunityConfig {
    private CommunityConfig() {}

    static final String REPO_URL = "https://github.com/NeeKinG-bot/valhall-native";
    static final String RELEASES_URL = "https://github.com/NeeKinG-bot/valhall-native/releases";
    static final String ISSUES_URL = "https://github.com/NeeKinG-bot/valhall-native/issues";
    static final String TELEGRAM_URL = "https://t.me/+8hu4DaOdrIw5NDJh";
    static final String SUPPORT_URL = "https://ko-fi.com/neeking";

    static void openTelegram(Activity a) {
        try {
            a.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(TELEGRAM_URL)));
        } catch (RuntimeException e) {
            Toast.makeText(a, TELEGRAM_URL, Toast.LENGTH_LONG).show();
        }
    }

    static void openSupport(Activity a) {
        if (!SUPPORT_URL.isEmpty()) {
            try {
                a.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(SUPPORT_URL)));
                return;
            } catch (RuntimeException ignored) {}
        }
        try {
            new android.app.AlertDialog.Builder(a)
                    .setTitle(I18n.t("Free Open-Source Project (GPLv3)", "Proyecto gratuito (GPLv3)"))
                    .setMessage(I18n.t(
                            "All features, SoC profiles and Mali optimizations are 100% free and open-source, with no subscriptions or paywalls.",
                            "Todas las funciones, perfiles por chip y optimizaciones Mali son 100 % gratuitas y de código abierto, sin suscripciones ni funciones bloqueadas."))
                    .setPositiveButton(I18n.t("View repository", "Ver repositorio"), (d, w) -> {
                        try { a.startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(REPO_URL))); }
                        catch (RuntimeException ignored) {}
                    })
                    .setNegativeButton(I18n.t("Close", "Cerrar"), null)
                    .show();
        } catch (RuntimeException e) {
            Toast.makeText(a, I18n.t("100% free project (GPLv3).", "Proyecto 100 % gratuito (GPLv3)."), Toast.LENGTH_LONG).show();
        }
    }
}
