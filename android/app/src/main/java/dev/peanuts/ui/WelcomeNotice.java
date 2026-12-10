package dev.peanuts.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import dev.nxnative.android.I18n;
import dev.nxnative.android.R;
import dev.peanuts.PeanutsPrefs;

/**
 * Non-intrusive welcome notice clarifying ARM Mali / Immortalis GPU scope,
 * GPLv3 freedom, and optional voluntary Ko-fi support.
 */
public final class WelcomeNotice {
    private WelcomeNotice() {}

    private static boolean shownThisSession;

    public static void showIfNeeded(Activity a) {
        if (a == null || a.isFinishing() || shownThisSession || PeanutsPrefs.welcomeDismissed(a)) return;
        shownThisSession = true;

        Dialog dlg = new Dialog(a);
        dlg.requestWindowFeature(Window.FEATURE_NO_TITLE);

        LinearLayout card = PUi.card(a);
        int pad = PUi.dp(a, 16);
        card.setPadding(pad, PUi.dp(a, 14), pad, PUi.dp(a, 14));
        card.setBackground(PUi.round(PUi.col(a, R.color.bn_card), PUi.dp(a, 20), PUi.col(a, R.color.bn_card_stroke), PUi.dp(a, 1)));

        // Header row: V badge + title & Mali subtitle
        LinearLayout header = PUi.row(a);
        header.setGravity(Gravity.CENTER_VERTICAL);
        header.addView(Themes.badge(a, 40));
        LinearLayout titles = new LinearLayout(a);
        titles.setOrientation(LinearLayout.VERTICAL);
        titles.setPadding(PUi.dp(a, 12), 0, 0, 0);
        titles.addView(PUi.text(a, I18n.t("Welcome to Valhall Native", "Bienvenido a Valhall Native"), 18, R.color.bn_text, 800));
        TextView sub = PUi.text(a, I18n.t("Built exclusively for ARM Mali & Immortalis GPUs", "Optimizado exclusivamente para GPUs ARM Mali e Immortalis"), 12.5f, R.color.bn_accent, 600);
        PUi.add(titles, sub, 2);
        header.addView(titles, PUi.weight());
        card.addView(header);

        // Scrollable body (so footer checkbox + buttons stay pinned and visible on any screen height)
        LinearLayout bodyCol = new LinearLayout(a);
        bodyCol.setOrientation(LinearLayout.VERTICAL);

        TextView intro = PUi.text(a, I18n.t(
                "Crafted specifically for ARM Mali & Immortalis devices (Dimensity, Helio, Tensor, Exynos Mali). Includes automatic per-SoC tuning for the best out-of-the-box performance while always respecting your manual settings.",
                "Diseñado especialmente para dispositivos con GPU ARM Mali e Immortalis (Dimensity, Helio, Tensor y Exynos Mali). Incluye perfiles automáticos por procesador para darte el mejor rendimiento desde el primer minuto, respetando siempre tus ajustes manuales."),
                13.5f, R.color.bn_text, 400);
        intro.setLineSpacing(0, 1.25f);
        bodyCol.addView(intro);

        TextView communityNote = PUi.text(a, I18n.t(
                "Free community project. Find updates, issue reporting and project links anytime in Settings › About.",
                "Proyecto comunitario y gratuito. Encuentra novedades, soporte y enlaces del proyecto cuando quieras en Ajustes › Acerca de."),
                12.5f, R.color.bn_text_2, 400);
        communityNote.setLineSpacing(0, 1.2f);
        PUi.add(bodyCol, communityNote, 10);

        ScrollView bodyScroll = new ScrollView(a);
        bodyScroll.setVerticalScrollBarEnabled(false);
        bodyScroll.addView(bodyCol, new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        LinearLayout.LayoutParams bsp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f);
        bsp.topMargin = PUi.dp(a, 10);
        card.addView(bodyScroll, bsp);

        // Footer: checkbox + single Continue button
        LinearLayout footer = PUi.row(a);
        footer.setGravity(Gravity.CENTER_VERTICAL);

        CheckBox dontShow = new CheckBox(a);
        dontShow.setText(I18n.t("Don't show again", "No volver a mostrar"));
        dontShow.setTextColor(PUi.col(a, R.color.bn_text));
        dontShow.setTextSize(13f);
        dontShow.setButtonTintList(ColorStateList.valueOf(PUi.col(a, R.color.bn_accent)));
        dontShow.setFocusable(true);
        footer.addView(dontShow, PUi.weight());

        TextView okBtn = PUi.button(a, I18n.t("Continue", "Continuar"), PUi.Kind.PRIMARY, v -> {
            if (dontShow.isChecked()) PeanutsPrefs.welcomeDismissed(a, true);
            dlg.dismiss();
        });
        okBtn.setFocusedByDefault(true);
        footer.addView(okBtn, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        PUi.add(card, footer, 10);

        dlg.setContentView(card);
        dlg.setCancelable(true);
        Window w = dlg.getWindow();
        if (w != null) {
            w.setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            int screenW = a.getResources().getDisplayMetrics().widthPixels;
            int maxW = Math.min(PUi.dp(a, 620), Math.round(screenW * 0.92f));
            w.setLayout(maxW, ViewGroup.LayoutParams.WRAP_CONTENT);
        }
        dlg.show();
    }
}
