package com.example.robotcleaner;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        getWindow().getDecorView().setSystemUiVisibility(
                View.SYSTEM_UI_FLAG_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
                        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
                        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
                        | View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        );
        setContentView(new RobotCleanerView(this));
    }

    private static class RobotCleanerView extends View {
        private enum Screen { HOME, DETAILS, SETTINGS }

        private Screen screen = Screen.HOME;
        private boolean turbo = false;
        private boolean dryWipe = true;

        private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.FILTER_BITMAP_FLAG | Paint.DITHER_FLAG);
        private final Paint text = new Paint(Paint.ANTI_ALIAS_FLAG | Paint.SUBPIXEL_TEXT_FLAG);
        private final Bitmap robot;
        private final Bitmap map;
        private final Bitmap battery;
        private final Bitmap grid;
        private final Bitmap gear;
        private final Bitmap mapDot;

        private final int deepBlue = Color.rgb(8, 56, 80);
        private final int panelBlue = Color.rgb(16, 75, 105);
        private final int primaryBlue = Color.rgb(30, 127, 197);
        private final int electricBlue = Color.rgb(5, 174, 224);
        private final int ice = Color.rgb(234, 243, 250);
        private final int whiteSoft = Color.rgb(248, 252, 255);
        private final int darkInk = Color.rgb(7, 58, 85);

        RobotCleanerView(Activity activity) {
            super(activity);
            setLayerType(View.LAYER_TYPE_SOFTWARE, null);
            setFocusable(true);
            robot = BitmapFactory.decodeResource(getResources(), R.drawable.robot_cleaner);
            map = BitmapFactory.decodeResource(getResources(), R.drawable.cleaning_map);
            battery = BitmapFactory.decodeResource(getResources(), R.drawable.ic_battery_ref);
            grid = BitmapFactory.decodeResource(getResources(), R.drawable.ic_grid_ref);
            gear = BitmapFactory.decodeResource(getResources(), R.drawable.ic_gear_ref);
            mapDot = BitmapFactory.decodeResource(getResources(), R.drawable.map_dot_ref);
        }

        @Override
        protected void onDraw(Canvas c) {
            super.onDraw(c);
            switch (screen) {
                case HOME:
                    drawHome(c);
                    break;
                case DETAILS:
                    drawDetails(c);
                    break;
                case SETTINGS:
                    drawSettings(c);
                    break;
            }
        }

        @Override
        public boolean onTouchEvent(MotionEvent e) {
            if (e.getAction() != MotionEvent.ACTION_UP) return true;
            float x = e.getX();
            float y = e.getY();
            float w = getWidth();
            float h = getHeight();

            if (screen == Screen.HOME) {
                if (y > h * 0.74f) {
                    if (x < w * 0.30f || x > w * 0.68f) {
                        screen = Screen.SETTINGS;
                    } else {
                        screen = Screen.DETAILS;
                    }
                } else if (x < w * 0.20f && y < h * 0.10f) {
                    screen = Screen.DETAILS;
                }
                invalidate();
                return true;
            }

            if (screen == Screen.DETAILS) {
                if (x < w * 0.24f && y < h * 0.10f) {
                    screen = Screen.HOME;
                } else if (x > w * 0.75f && y > h * 0.63f && y < h * 0.78f) {
                    screen = Screen.SETTINGS;
                }
                invalidate();
                return true;
            }

            if (screen == Screen.SETTINGS) {
                if (x < w * 0.18f && y < h * 0.08f) {
                    screen = Screen.HOME;
                } else if (y > sy(432, 747, h) && y < sy(484, 747, h)) {
                    turbo = !turbo;
                } else if (y > sy(494, 747, h) && y < sy(546, 747, h)) {
                    dryWipe = !dryWipe;
                } else if (y > h * 0.78f) {
                    screen = Screen.HOME;
                }
                invalidate();
                return true;
            }
            return true;
        }

        private void drawHome(Canvas c) {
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

        private void drawDetails(Canvas c) {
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
            drawMetric(c, "23.0", "m²", "Cleaning\nArea", leftX, sy(644, 766, h), sx(1, 377, w), w, h, 377);
            p.setColor(Color.rgb(43, 110, 140));
            c.drawRect(sx(183, 377, w), sy(629, 766, h), sx(184, 377, w), sy(688, 766, h), p);
            drawMetric(c, "20", "min", "Cleaning\nTime", rightX, sy(644, 766, h), sx(1, 377, w), w, h, 377);
        }

        private void drawSettings(Canvas c) {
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

        private void drawSettingRow(Canvas c, int index, String label, String value, boolean chevron, boolean toggle, boolean checked, float w, float h) {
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

        private void drawMetric(Canvas c, String value, String unit, String label, float x, float baseline, float s, float w, float h, float refW) {
            text.setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD));
            text.setColor(whiteSoft);
            text.setTextAlign(Paint.Align.LEFT);
            text.setTextSize(sx(27, refW, w));
            c.drawText(value, x, baseline, text);
            float valW = text.measureText(value);
            text.setTextSize(sx(11, refW, w));
            c.drawText(unit, x + valW + sx(5, refW, w), baseline - sy(7, 766, h), text);
            text.setColor(argb(90, 255, 255, 255));
            text.setTextSize(sx(13, refW, w));
            text.setTypeface(Typeface.create(Typeface.SANS_SERIF, Typeface.BOLD));
            c.drawText(label.split("\\n")[0], x, baseline + sy(30, 766, h), text);
            c.drawText(label.split("\\n")[1], x, baseline + sy(45, 766, h), text);
        }

        private void drawBitmap(Canvas c, Bitmap b, float x, float y, float bw, float bh) {
            if (b == null) return;
            RectF r = new RectF(x, y, x + bw, y + bh);
            p.setAlpha(255);
            p.setShader(null);
            p.setFilterBitmap(true);
            c.drawBitmap(b, null, r, p);
        }

        private void drawTextCenter(Canvas c, String s, float size, int style, int color, float x, float baseline) {
            text.setShader(null);
            text.setTextSize(size);
            text.setTypeface(Typeface.create(Typeface.SANS_SERIF, style));
            text.setColor(color);
            text.setTextAlign(Paint.Align.CENTER);
            c.drawText(s, x, baseline, text);
        }

        private void drawTextLeft(Canvas c, String s, float size, int style, int color, float x, float baseline) {
            text.setShader(null);
            text.setTextSize(size);
            text.setTypeface(Typeface.create(Typeface.SANS_SERIF, style));
            text.setColor(color);
            text.setTextAlign(Paint.Align.LEFT);
            c.drawText(s, x, baseline, text);
        }

        private void drawTextRight(Canvas c, String s, float size, int style, int color, float x, float baseline) {
            text.setShader(null);
            text.setTextSize(size);
            text.setTypeface(Typeface.create(Typeface.SANS_SERIF, style));
            text.setColor(color);
            text.setTextAlign(Paint.Align.RIGHT);
            c.drawText(s, x, baseline, text);
        }

        private void drawMenu(Canvas c, float x, float y, float s, int color) {
            p.setShader(null);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeCap(Paint.Cap.ROUND);
            p.setStrokeWidth(2.1f * s);
            p.setColor(color);
            c.drawLine(x, y, x + 11 * s, y, p);
            c.drawLine(x + 8 * s, y + 8 * s, x + 20 * s, y + 8 * s, p);
            p.setStyle(Paint.Style.FILL);
        }

        private void drawBack(Canvas c, float x, float y, float s, int color) {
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

        private void drawChevron(Canvas c, float x, float y, float s, int color) {
            p.setShader(null);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeCap(Paint.Cap.ROUND);
            p.setStrokeWidth(2f * s);
            p.setColor(color);
            c.drawLine(x - 3 * s, y - 6 * s, x + 3 * s, y, p);
            c.drawLine(x + 3 * s, y, x - 3 * s, y + 6 * s, p);
            p.setStyle(Paint.Style.FILL);
        }

        private void drawCircleIconBackground(Canvas c, float cx, float cy, float r, int color, float shadow) {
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

        private void drawPower(Canvas c, float cx, float cy, float r, int color) {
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

        private void drawAlarm(Canvas c, float cx, float cy, float r, int color) {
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

        private void drawCalendar(Canvas c, float cx, float cy, float r, int color) {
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

        private void drawSmallInfo(Canvas c, float cx, float cy, float r) {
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

        private void drawSwitch(Canvas c, float x, float y, float sw, float sh, boolean checked) {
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

        private static float sx(float x, float refW, float w) { return x / refW * w; }
        private static float sy(float y, float refH, float h) { return y / refH * h; }
        private static int argb(int a, int r, int g, int b) { return Color.argb(a, r, g, b); }
    }
}
