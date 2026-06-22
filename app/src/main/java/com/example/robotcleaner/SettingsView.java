package com.example.robotcleaner;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.MotionEvent;

public class SettingsView extends BaseView {
    private boolean turbo = false;
    private boolean dryWipe = true;
    private NavigationListener listener;

    public SettingsView(Context context, NavigationListener listener) {
        super(context);
        this.listener = listener;
    }

    @Override
    protected void onDraw(Canvas c) {
        super.onDraw(c);
        float w = getWidth();
        float h = getHeight();
        p.setShader(null);
        p.setColor(Color.WHITE);
        c.drawRect(0, 0, w, h, p);

        drawBack(c, sx(18, 344, w), sy(25, 747, h), sx(1, 344, w), darkInk);
        drawTextCenter(c, "Settings", sx(17, 344, w), Typeface.BOLD, darkInk, w / 2f, sy(80, 747, h));

        drawSettingRow(c, 0, "Name", "Enter name here", false, false, false, w, h);
        drawSettingRow(c, 1, "Time", "09:30", true, false, false, w, h);
        drawSettingRow(c, 2, "Repeat", "Mo", true, false, false, w, h);
        drawSettingRow(c, 3, "Area size", "23.0 m²", true, false, false, w, h);
        drawSettingRow(c, 4, "Cleaning\npattern", "Combine modes", true, false, false, w, h);
        drawSettingRow(c, 5, "Turbo", "", false, true, turbo, w, h);
        drawSettingRow(c, 6, "Dry wipe", "", false, true, dryWipe, w, h);

        drawTextCenter(c, "Discard Schedule", sx(15, 344, w), Typeface.BOLD, primaryBlue, w / 2f, sy(612, 747, h));

        RectF btnShadow = new RectF(sx(18, 344, w), sy(653, 747, h), sx(320, 344, w), sy(712, 747, h));
        p.setColor(argb(50, 30, 127, 197));
        p.setShadowLayer(sx(17, 344, w), 0, sx(12, 344, w), argb(65, 30, 127, 197));
        c.drawRoundRect(btnShadow, sx(8, 344, w), sx(8, 344, w), p);
        p.setShadowLayer(0, 0, 0, Color.TRANSPARENT);
        p.setColor(primaryBlue);
        c.drawRoundRect(btnShadow, sx(8, 344, w), sx(8, 344, w), p);
        drawTextCenter(c, "Save schedule", sx(15, 344, w), Typeface.BOLD, whiteSoft, w / 2f, sy(689, 747, h));
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        if (e.getAction() != MotionEvent.ACTION_UP) return true;
        float x = e.getX();
        float y = e.getY();
        float w = getWidth();
        float h = getHeight();

        if (x < w * 0.18f && y < h * 0.08f) {
            if (listener != null) listener.goHome();
            return true;
        }
        if (y > sy(432, 747, h) && y < sy(484, 747, h)) {
            turbo = !turbo;
            invalidate();
            return true;
        }
        if (y > sy(494, 747, h) && y < sy(546, 747, h)) {
            dryWipe = !dryWipe;
            invalidate();
            return true;
        }
        if (y > h * 0.78f) {
            if (listener != null) listener.goHome();
            return true;
        }
        return true;
    }
}