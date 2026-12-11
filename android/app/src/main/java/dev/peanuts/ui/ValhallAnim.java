package dev.peanuts.ui;

import android.view.MotionEvent;
import android.view.View;
import android.view.animation.DecelerateInterpolator;

/**
 * Lightweight, non-blocking UI transitions for Valhall Native.
 * Respects {@link Motion#on()} so reduced-motion mode skips every animation.
 */
public final class ValhallAnim {
    private static final DecelerateInterpolator DECEL = new DecelerateInterpolator(1.6f);

    private ValhallAnim() {}

    /** Subtle 160ms alpha + 8dp upward glide when opening or switching a UI section. */
    public static void fadeSlideIn(View v) {
        if (v == null || !Motion.on()) return;
        v.animate().cancel();
        float dy = 8f * v.getResources().getDisplayMetrics().density;
        v.setAlpha(0f);
        v.setTranslationY(dy);
        v.animate()
                .alpha(1f)
                .translationY(0f)
                .setDuration(160L)
                .setInterpolator(DECEL)
                .withLayer()
                .start();
    }

    /** Tactile 0.97x micro-press spring that never intercepts or consumes click events. */
    public static void bindPressSpring(View v) {
        if (v == null || !Motion.on()) return;
        v.setOnTouchListener((view, ev) -> {
            if (!view.isEnabled()) return false;
            int action = ev.getActionMasked();
            if (action == MotionEvent.ACTION_DOWN) {
                view.animate().scaleX(0.97f).scaleY(0.97f).setDuration(80L).setInterpolator(DECEL).start();
            } else if (action == MotionEvent.ACTION_UP || action == MotionEvent.ACTION_CANCEL) {
                view.animate().scaleX(1f).scaleY(1f).setDuration(130L).setInterpolator(DECEL).start();
            }
            return false;
        });
    }
}
