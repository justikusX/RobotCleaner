package com.example.robotcleaner;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.View;

public abstract class BaseView extends View {
    protected final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG | Paint.DITHER_FLAG);
    protected final Paint text = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.SUBPIXEL_TEXT_FLAG);

    // Общие цвета (можно вынести из каждого класса, но оставим здесь для удобства)
    protected static final int deepBlue = Color.rgb(8, 56, 80);
    protected static final int panelBlue = Color.rgb(16, 75, 105);
    protected static final int primaryBlue = Color.rgb(30, 127, 197);
    protected static final int electricBlue = Color.rgb(5, 174, 224);
    protected static final int ice = Color.rgb(234, 243, 250);
    protected static final int whiteSoft = Color.rgb(248, 252, 255);
    protected static final int darkInk = Color.rgb(7, 58, 85);

    public BaseView(Context context) {
        super(context);
        setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        setFocusable(true);
    }

    // Вспомогательные методы масштабирования
    protected static float sx(float x, float refW, float w) { return x / refW * w; }
    protected static float sy(float y, float refH, float h) { return y / refH * h; }
    protected static int argb(int a, int r, int g, int b) { return Color.argb(a, r, g, b); }

    // Общие методы рисования
    protected void drawBitmap(Canvas c, Bitmap b, float x, float y, float bw, float bh) {
        if (b == null) return;
        RectF r = new RectF(x, y, x + bw, y + bh);
        p.setAlpha(255);
        p.setShader(null);
        p.setFilterBitmap(true);
        c.drawBitmap(b, null, r, p);
    }

    protected void drawTextCenter(Canvas c, String s, float size, int style, int color, float x, float baseline) {
        text.setShader(null);
        text.setTextSize(size);
        text.setTypeface(Typeface.create(Typeface.SANS_SERIF, style));
        text.setColor(color);
        text.setTextAlign(Paint.Align.CENTER);
        c.drawText(s, x, baseline, text);
    }

    protected void drawTextLeft(Canvas c, String s, float size, int style, int color, float x, float baseline) {
        text.setShader(null);
        text.setTextSize(size);
        text.setTypeface(Typeface.create(Typeface.SANS_SERIF, style));
        text.setColor(color);
        text.setTextAlign(Paint.Align.LEFT);
        c.drawText(s, x, baseline, text);
    }

    protected void drawTextRight(Canvas c, String s, float size, int style, int color, float x, float baseline) {
        text.setShader(null);
        text.setTextSize(size);
        text.setTypeface(Typeface.create(Typeface.SANS_SERIF, style));
        text.setColor(color);
        text.setTextAlign(Paint.Align.RIGHT);
        c.drawText(s, x, baseline, text);
    }

    protected void drawMenu(Canvas c, float x, float y, float s, int color) {
        p.setShader(null);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setStrokeWidth(2.1f * s);
        p.setColor(color);
        c.drawLine(x, y, x + 11 * s, y, p);
        c.drawLine(x + 8 * s, y + 8 * s, x + 20 * s, y + 8 * s, p);
        p.setStyle(Paint.Style.FILL);
    }

    protected void drawBack(Canvas c, float x, float y, float s, int color) {
        p.setShader(null);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setStrokeWidth(2.2f * s);
        p.setColor(color);
        c.drawLine(x + 9 * s, y, x, y + 7 * s, p);
        c.drawLine(x, y + 7 * s, x + 9 * s, y + 14 * s, p);
        c.drawLine(x + 1 * s, y + 7 * s, x + 14 * s, y + 7 * s, p);
        p.setStyle(Paint.Style.FILL);
    }

    protected void drawChevron(Canvas c, float x, float y, float s, int color) {
        p.setShader(null);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setStrokeWidth(2f * s);
        p.setColor(color);
        c.drawLine(x - 3 * s, y - 6 * s, x + 3 * s, y, p);
        c.drawLine(x + 3 * s, y, x - 3 * s, y + 6 * s, p);
        p.setStyle(Paint.Style.FILL);
    }

    protected void drawCircleIconBackground(Canvas c, float cx, float cy, float r, int color, float shadow) {
        p.setShader(null);
        if (shadow > 0) {
            p.setColor(argb(65, 20, 129, 200));
            p.setShadowLayer(shadow, 0, shadow * 0.60f, argb(58, 20, 129, 200));
            c.drawCircle(cx, cy, r, p);
            p.setShadowLayer(0, 0, 0, Color.TRANSPARENT);
        }
        p.setColor(color);
        c.drawCircle(cx, cy, r, p);
    }

    protected void drawPower(Canvas c, float cx, float cy, float r, int color) {
        p.setShader(null);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setStrokeWidth(r * 0.13f);
        p.setColor(color);
        c.drawLine(cx, cy - r * 0.82f, cx, cy - r * 0.15f, p);
        RectF a = new RectF(cx - r * 0.65f, cy - r * 0.38f, cx + r * 0.65f, cy + r * 0.92f);
        c.drawArc(a, 140, 260, false, p);
        p.setStyle(Paint.Style.FILL);
    }

    protected void drawAlarm(Canvas c, float cx, float cy, float r, int color) {
        p.setShader(null);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setStrokeWidth(r * 0.075f);
        p.setColor(color);
        c.drawCircle(cx, cy + r * 0.06f, r * 0.43f, p);
        c.drawLine(cx - r * 0.30f, cy - r * 0.55f, cx - r * 0.52f, cy - r * 0.36f, p);
        c.drawLine(cx + r * 0.30f, cy - r * 0.55f, cx + r * 0.52f, cy - r * 0.36f, p);
        c.drawLine(cx, cy, cx, cy - r * 0.23f, p);
        c.drawLine(cx, cy, cx + r * 0.22f, cy - r * 0.10f, p);
        p.setStyle(Paint.Style.FILL);
    }

    protected void drawCalendar(Canvas c, float cx, float cy, float r, int color) {
        p.setShader(null);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setStrokeWidth(r * 0.07f);
        p.setColor(color);
        RectF rect = new RectF(cx - r * 0.50f, cy - r * 0.42f, cx + r * 0.50f, cy + r * 0.50f);
        c.drawRoundRect(rect, r * 0.10f, r * 0.10f, p);
        c.drawLine(rect.left, rect.top + r * 0.22f, rect.right, rect.top + r * 0.22f, p);
        c.drawLine(cx - r * 0.28f, cy - r * 0.57f, cx - r * 0.28f, cy - r * 0.28f, p);
        c.drawLine(cx + r * 0.28f, cy - r * 0.57f, cx + r * 0.28f, cy - r * 0.28f, p);
        p.setStyle(Paint.Style.FILL);
        p.setAlpha(140);
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 2; j++) {
                c.drawCircle(rect.left + r * 0.25f + i * r * 0.24f, rect.top + r * 0.43f + j * r * 0.20f, r * 0.035f, p);
            }
        }
        p.setAlpha(255);
    }

    protected void drawSmallInfo(Canvas c, float cx, float cy, float r) {
        p.setShader(null);
        p.setColor(Color.rgb(10, 59, 87));
        c.drawCircle(cx, cy, r, p);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setStrokeWidth(r * 0.18f);
        p.setColor(primaryBlue);
        c.drawPoint(cx, cy - r * 0.42f, p);
        c.drawLine(cx, cy - r * 0.06f, cx, cy + r * 0.48f, p);
        p.setStyle(Paint.Style.FILL);
    }

    protected void drawSwitch(Canvas c, float x, float y, float sw, float sh, boolean checked) {
        float trackTop = y + sh * 0.13f;
        RectF track = new RectF(x, trackTop, x + sw, y + sh * 0.88f);
        p.setShader(null);
        p.setColor(checked ? primaryBlue : Color.rgb(186, 201, 214));
        c.drawRoundRect(track, track.height() / 2f, track.height() / 2f, p);
        float r = sh * 0.36f;
        float cx = checked ? x + sw - r - sw * 0.08f : x + r + sw * 0.08f;
        float cy = y + sh * 0.50f;
        p.setColor(argb(35, 0, 0, 0));
        c.drawCircle(cx + sw * 0.02f, cy + sh * 0.04f, r * 1.10f, p);
        p.setColor(whiteSoft);
        c.drawCircle(cx, cy, r, p);
        if (checked) {
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeCap(Paint.Cap.ROUND);
            p.setStrokeWidth(sw * 0.045f);
            p.setColor(whiteSoft);
            c.drawLine(cx - r * 0.55f, cy - r * 0.10f, cx - r * 0.20f, cy + r * 0.25f, p);
            c.drawLine(cx - r * 0.20f, cy + r * 0.25f, cx + r * 0.55f, cy - r * 0.55f, p);
            p.setStyle(Paint.Style.FILL);
        }
    }

    protected void drawMetric(Canvas c, String value, String unit, String label, float x, float baseline, float s, float w, float h, float refW, float refH) {
        text.setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD));
        text.setColor(whiteSoft);
        text.setTextAlign(Paint.Align.LEFT);
        text.setTextSize(sx(27, refW, w));
        c.drawText(value, x, baseline, text);
        float valW = text.measureText(value);
        text.setTextSize(sx(11, refW, w));
        c.drawText(unit, x + valW + sx(5, refW, w), baseline - sy(7, refH, h), text);
        text.setColor(argb(90, 255, 255, 255));
        text.setTextSize(sx(13, refW, w));
        text.setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD));
        String[] lines = label.split("\\n");
        c.drawText(lines[0], x, baseline + sy(30, refH, h), text);
        if (lines.length > 1)
            c.drawText(lines[1], x, baseline + sy(45, refH, h), text);
    }

    protected void drawSettingRow(Canvas c, int index, String label, String value, boolean chevron, boolean toggle, boolean checked, float w, float h) {
        float x = sx(18, 344, w);
        float y = sy(122 + index * 62, 747, h);
        float rw = sx(302, 344, w);
        float rh = sy(52, 747, h);
        RectF r = new RectF(x, y, x + rw, y + rh);
        p.setColor(ice);
        c.drawRoundRect(r, sx(7, 344, w), sx(7, 344, w), p);
        if (index == 6) {
            p.setColor(primaryBlue);
            c.drawRect(x, y, x + sx(3, 344, w), y + rh, p);
        }
        int labelColor = checked && toggle ? primaryBlue : Color.rgb(181, 210, 229);
        if (label.contains("\n")) {
            drawTextLeft(c, "Cleaning", sx(13, 344, w), Typeface.BOLD, labelColor, x + sx(30, 344, w), y + sy(22, 747, h));
            drawTextLeft(c, "pattern", sx(13, 344, w), Typeface.BOLD, labelColor, x + sx(30, 344, w), y + sy(34, 747, h));
        } else {
            drawTextLeft(c, label, sx(13, 344, w), Typeface.BOLD, labelColor, x + sx(30, 344, w), y + sy(31, 747, h));
        }
        if (toggle) {
            drawSwitch(c, x + rw - sx(53, 344, w), y + sy(14, 747, h), sx(38, 344, w), sy(24, 747, h), checked);
        } else {
            drawTextRight(c, value, sx(13, 344, w), Typeface.BOLD, primaryBlue, x + rw - sx(48, 344, w), y + sy(31, 747, h));
            if (chevron) drawChevron(c, x + rw - sx(23, 344, w), y + sy(26, 747, h), sx(1, 344, w), primaryBlue);
        }
    }
}