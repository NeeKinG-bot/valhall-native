package dev.peanuts.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.LinearInterpolator;

import dev.nxnative.android.R;

/**
 * Valhall Forge emblem for About and the companion screen: draws the Valhall Forge icon inside a subtle pulsing ember ring.
 */
public final class CrackedPeanut extends View {
    private static final long BREATH_MS = 6000;
    private final Drawable icon;
    private final Paint glow = new Paint(Paint.ANTI_ALIAS_FLAG);
    private ValueAnimator anim;
    private float phase = 0f;

    public CrackedPeanut(Context c) {
        super(c);
        icon = c.getDrawable(R.drawable.pn_icon_valhall_forge);
        glow.setStyle(Paint.Style.STROKE);
        setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
    }

    @Override protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!Motion.on() || !ValueAnimator.areAnimatorsEnabled()) return;
        anim = ValueAnimator.ofFloat(0f, (float) (2 * Math.PI));
        anim.setDuration(BREATH_MS);
        anim.setRepeatCount(ValueAnimator.INFINITE);
        anim.setInterpolator(new LinearInterpolator());
        anim.addUpdateListener(v -> { phase = (float) v.getAnimatedValue(); invalidate(); });
        anim.start();
    }

    @Override protected void onDetachedFromWindow() {
        if (anim != null) { anim.cancel(); anim = null; }
        super.onDetachedFromWindow();
    }

    @Override protected void onDraw(Canvas c) {
        int w = getWidth(), h = getHeight();
        int size = Math.min(w, h);
        if (size <= 0) return;
        float cx = w / 2f, cy = h / 2f;
        float pulse = 0.5f + 0.5f * (float) Math.sin(phase);
        glow.setColor(0xFFF59E0B);
        glow.setAlpha(45 + Math.round(55 * pulse));
        glow.setStrokeWidth(Math.max(2f, size * 0.03f));
        c.drawCircle(cx, cy, size * (0.43f + 0.02f * pulse), glow);
        if (icon != null) {
            int pad = Math.round(size * (0.14f - 0.015f * pulse));
            icon.setBounds((w - size) / 2 + pad, (h - size) / 2 + pad, (w + size) / 2 - pad, (h + size) / 2 - pad);
            icon.draw(c);
        }
    }
}
