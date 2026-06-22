package com.example.robotcleaner;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.view.MotionEvent;

public class DetailsView extends BaseView {
    private final Bitmap battery;
    private final Bitmap map;
    private final Bitmap mapDot;
    private final Bitmap grid;
    private final Bitmap gear;
    private NavigationListener listener;

    public DetailsView(Context context, NavigationListener listener) {
        super(context);
        this.listener = listener;
        battery = BitmapFactory.decodeResource(getResources(), R.drawable.ic_battery_ref);
        map = BitmapFactory.decodeResource(getResources(), R.drawable.cleaning_map);
        mapDot = BitmapFactory.decodeResource(getResources(), R.drawable.map_dot_ref);
        grid = BitmapFactory.decodeResource(getResources(), R.drawable.ic_grid_ref);
        gear = BitmapFactory.decodeResource(getResources(), R.drawable.ic_gear_ref);
    }

    @Override
    protected void onDraw(Canvas c) {
        super.onDraw(c);
        float w = getWidth();
        float h = getHeight();
        p.setShader(null);
        p.setColor(deepBlue);
        c.drawRoundRect(new RectF(0, 0, w, h), sx(30, 377, w), sx(30, 377, w), p);

        drawMenu(c, sx(36, 377, w), sy(33, 766, h), sx(1, 377, w), whiteSoft);
        drawBitmap(c, battery, sx(313, 377, w), sy(29, 766, h), sx(25, 377, w), sy(14, 766, h));
        drawTextCenter(c, "Cleaning Details", sx(19, 377, w), Typeface.BOLD, whiteSoft, w / 2f, sy(88, 766, h));

        RectF panel = new RectF(sx(17, 377, w), sy(113, 766, h), sx(360, 377, w), sy(723, 766, h));
        p.setColor(panelBlue);
        p.setShadowLayer(0, 0, 0, Color.TRANSPARENT);
        c.drawRoundRect(panel, sx(25, 377, w), sx(25, 377, w), p);

        drawTextCenter(c, "09:30", sx(27, 377, w), Typeface.BOLD, whiteSoft, w / 2f, sy(161, 766, h));
        drawTextCenter(c, "Start Time", sx(13, 377, w), Typeface.BOLD, argb(58, 255, 255, 255), w / 2f, sy(187, 766, h));

        float mapX = sx(27, 377, w);
        float mapY = sy(233, 766, h);
        float mapW = sx(322, 377, w);
        float mapH = mapW * 259f / 322f;
        drawBitmap(c, map, mapX, mapY, mapW, mapH);
        drawBitmap(c, mapDot, mapX + mapW * 0.80f, mapY + mapH * 0.60f, sx(20, 377, w), sx(20, 377, w));

        drawBitmap(c, grid, sx(33, 377, w), sy(536, 766, h), sx(26, 377, w), sx(26, 377, w));
        drawSmallInfo(c, sx(74, 377, w), sy(549, 766, h), sx(12, 377, w));
        drawBitmap(c, gear, sx(310, 377, w), sy(535, 766, h), sx(24, 377, w), sx(24, 377, w));

        float leftX = sx(80, 377, w);
        float rightX = sx(218, 377, w);
        drawMetric(c, "23.0", "m²", "Cleaning\nArea", leftX, sy(644, 766, h), sx(1, 377, w), w, h, 377, 766);
        p.setColor(Color.rgb(43, 110, 140));
        c.drawRect(sx(183, 377, w), sy(629, 766, h), sx(184, 377, w), sy(688, 766, h), p);
        drawMetric(c, "20", "min", "Cleaning\nTime", rightX, sy(644, 766, h), sx(1, 377, w), w, h, 377, 766);
    }

    @Override
    public boolean onTouchEvent(MotionEvent e) {
        if (e.getAction() != MotionEvent.ACTION_UP) return true;
        float x = e.getX();
        float y = e.getY();
        float w = getWidth();
        float h = getHeight();

        if (x < w * 0.24f && y < h * 0.10f) {
            if (listener != null) listener.goHome();
            return true;
        }
        if (x > w * 0.75f && y > h * 0.63f && y < h * 0.78f) {
            if (listener != null) listener.goSettings();
            return true;
        }
        return true;
    }
}