package com.example.robotcleaner;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.MotionEvent;

public class HomeView extends BaseView {
    private final Bitmap robot;
    private final Bitmap battery;
    private NavigationListener listener;

    public HomeView(Context context, NavigationListener listener) {
        super(context);
        this.listener = listener;
        robot = BitmapFactory.decodeResource(getResources(), R.drawable.robot_cleaner);
        battery = BitmapFactory.decodeResource(getResources(), R.drawable.ic_battery_ref);
    }

    @Override
    protected void onDraw(Canvas c) {
        super.onDraw(c);
        float w = getWidth();
        float h = getHeight();
        p.setShader(null);
        p.setColor(ice);
        c.drawRect(0, 0, w, h, p);

        float topH = h * 557f / 754f;
        RectF top = new RectF(0, 0, w, topH);
        p.setShader(new LinearGradient(0, 0, 0, topH, Color.rgb(35, 114, 191), Color.rgb(7, 150, 210), Shader.TileMode.CLAMP));
        c.drawRoundRect(top, sx(32, 348, w), sx(32, 348, w), p);
        p.setShader(null);

        drawMenu(c, sx(32, 348, w), sy(27, 754, h), sx(1, 348, w), whiteSoft);
        drawBitmap(c, battery, sx(306, 348, w), sy(26, 754, h), sx(25, 348, w), sy(14, 754, h));

        drawTextCenter(c, "Robot Cleaner", sx(18, 348, w), Typeface.BOLD, whiteSoft, w / 2f, sy(85, 754, h));
        drawTextCenter(c, "The bin is empty!", sx(13, 348, w), Typeface.BOLD, argb(142, 255, 255, 255), w / 2f, sy(115, 754, h));

        drawBitmap(c, robot, sx(14, 348, w), sy(145, 754, h), sx(320, 348, w), sy(337, 754, h));

        drawTextCenter(c, "Charging completed", sx(13, 348, w), Typeface.BOLD, whiteSoft, w / 2f, sy(529, 754, h));

        float yButtons = sy(623, 754, h);
        drawCircleIconBackground(c, sx(56, 348, w), yButtons, sx(24, 348, w), Color.rgb(221, 235, 245), 0);
        drawAlarm(c, sx(56, 348, w), yButtons, sx(24, 348, w), Color.rgb(140, 184, 215));

        drawCircleIconBackground(c, sx(174, 348, w), yButtons, sx(34, 348, w), Color.rgb(248, 252, 255), sx(25, 348, w));
        drawPower(c, sx(174, 348, w), yButtons, sx(23, 348, w), primaryBlue);

        drawCircleIconBackground(c, sx(299, 348, w), yButtons, sx(24, 348, w), Color.rgb(221, 235, 245), 0);
        drawCalendar(c, sx(299, 348, w), yButtons, sx(23, 348, w), Color.rgb(140, 184, 215));

        drawTextLeft(c, "Clean", sx(13, 348, w), Typeface.BOLD, Color.rgb(179, 209, 229), sx(32, 348, w), sy(716, 754, h));
        drawTextRight(c, "Enter device", sx(14, 348, w), Typeface.BOLD, primaryBlue, sx(318, 348, w), sy(716, 754, h));
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        if (e.getAction() != MotionEvent.ACTION_UP) return true;
        float x = e.getX();
        float y = e.getY();
        float w = getWidth();
        float h = getHeight();

        if (y > h * 0.74f) {
            if (x < w * 0.30f || x > w * 0.68f) {
                if (listener != null) listener.goSettings();
            } else {
                if (listener != null) listener.goDetails();
            }
            return true;
        }
        if (x < w * 0.20f && y < h * 0.10f) {
            if (listener != null) listener.goDetails();
        }
        return true;
    }
}