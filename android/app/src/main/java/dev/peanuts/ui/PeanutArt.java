package dev.peanuts.ui;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;

/**
 * Valhall Forge V-emblem in 108×108 coordinates (replaces legacy peanut shell art across StartCover, SetupPeanut, AmiiboShow, CrackingPeanut, and Crack).
 * Preserves the exact {@code draw} method signatures and {@code ZIG} constant for source compatibility.
 */
final class PeanutArt {
    static final float[] ZIG = {54, 18, 57, 27, 51, 36, 57, 45, 52, 54, 57, 63, 51, 72, 56, 81, 54, 92};
    private final Paint fill = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint line = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Path leftWing = new Path();
    private final Path rightWing = new Path();

    PeanutArt() {
        leftWing.moveTo(28f, 30f);
        leftWing.lineTo(41.5f, 30f);
        leftWing.lineTo(51.75f, 50.5f);
        leftWing.lineTo(45f, 64f);
        leftWing.close();

        rightWing.moveTo(66.5f, 30f);
        rightWing.lineTo(80f, 30f);
        rightWing.lineTo(54f, 82f);
        rightWing.lineTo(47.25f, 68.5f);
        rightWing.close();

        line.setStyle(Paint.Style.STROKE);
        line.setStrokeJoin(Paint.Join.ROUND);
        line.setStrokeCap(Paint.Cap.ROUND);
    }

    void draw(Canvas c, float crackT, float swing, float deg, int alpha) {
        draw(c, crackT, swing, deg, alpha, 0, 0, 0);
    }

    void draw(Canvas c, float crackT, float swing, float deg, int alpha, float shellDrop, float dropTop, float dropBottom) {
        float fade = 1f - Math.max(shellDrop, Math.min(dropTop, dropBottom));
        int finalAlpha = Math.max(0, Math.min(255, Math.round(alpha * fade)));
        if (finalAlpha <= 0) return;

        int layer = finalAlpha < 255 ? c.saveLayerAlpha(0, 0, 108, 108, finalAlpha) : -1;
        c.save();
        if (shellDrop > 0f) c.translate(0f, 30f * shellDrop * shellDrop);

        // Obsidian forge disc
        fill.setColor(0xFF141820);
        fill.setAlpha(255);
        c.drawCircle(54f, 54f, 44f, fill);

        // Subtle slate rim + amber ember glow driven by crackT/swing progress
        line.setColor(0xFF2E3748);
        line.setAlpha(255);
        line.setStrokeWidth(2.4f);
        c.drawCircle(54f, 54f, 44f, line);

        float pulse = Math.max(0.25f, Math.min(1f, 0.35f + 0.45f * crackT + 0.2f * swing));
        line.setColor(0xFFF59E0B);
        line.setAlpha(Math.round(180 * pulse));
        line.setStrokeWidth(3.0f);
        c.drawCircle(54f, 54f, 44f, line);

        // Valhall Forge wings centered slightly scaled inside the disc
        c.save();
        c.scale(0.84f, 0.84f, 54f, 56f);
        fill.setColor(0xFFF59E0B);
        fill.setAlpha(255);
        c.drawPath(leftWing, fill);
        fill.setColor(0xFF38BDF8);
        fill.setAlpha(255);
        c.drawPath(rightWing, fill);
        c.restore();

        c.restore();
        if (layer >= 0) c.restoreToCount(layer);
    }
}
