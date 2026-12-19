package com.example.czujnikinowe;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceView;

import java.util.Arrays;

public class MyBestSurfaceView extends SurfaceView {

    private static float base_line = 300.0f;

    private float pos_x = 0.0f;
    private float pos_y = 0.0f;
    private float []acc_tab = null;
    private int tab_position = 0;

    @Override
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);

        if (acc_tab != null) {
            acc_tab = null;
        }
        acc_tab = new float[getWidth()*4];
        for (int i = 0; i < getWidth(); i++) {
            acc_tab[i*4+0] = i;
            acc_tab[i*4+1] = base_line;
            acc_tab[i*4+2] = i+1;
            acc_tab[i*4+3] = base_line;
        }
        tab_position = 0;

        Log.i("ACC", String.format("Size: %d x %d", getWidth(), getHeight()));
    }

    private void init() {
        setWillNotDraw(false);
    }

    public void setPosXFromGravity(float gravity_x) {
        if (gravity_x > 9.81f) {
            gravity_x = 9.81f;
        } else if (gravity_x < -9.81f) {
            gravity_x = -9.81f;
        }
        pos_x = (getWidth() / 2.0f) * (gravity_x / 9.81f);
    }

    public void setPosYFromGravity(float gravity_y) {
        if (gravity_y > 9.81f) {
            gravity_y = 9.81f;
        } else if (gravity_y < -9.81f) {
            gravity_y = -9.81f;
        }
        pos_y = (getHeight() / 2.0f) * (gravity_y / 9.81f);
    }

    public void setAcceleration(float a) {
        if (acc_tab == null) {
            return;
        }

        if (acc_tab.length == 0) {
            return;
        }
        float value = base_line - (a * 20.0f);
        acc_tab[tab_position+0] = tab_position;
        if (tab_position == 0) {
            acc_tab[tab_position+1] = acc_tab[acc_tab.length-1];
        } else {
            acc_tab[tab_position+1] = acc_tab[tab_position-1];
        }
        acc_tab[tab_position+2] = tab_position+1;
        acc_tab[tab_position+3] = value;
        tab_position += 4;
        if (tab_position >= acc_tab.length) {
            tab_position = 0;
            Log.i("ACC", "Start again");
        }
    }

    public MyBestSurfaceView(Context context) {
        super(context);
        init();
    }

    public MyBestSurfaceView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public MyBestSurfaceView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    public MyBestSurfaceView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        Paint paint = new Paint();

        canvas.drawRGB(255, 0, 255);
        float center_x = canvas.getWidth() / 2.0f;
        float center_y = canvas.getHeight() / 2.0f;
        float radius_big = Math.min(canvas.getHeight(), canvas.getWidth()) / 15.0f;
        float radius_small = Math.min(canvas.getHeight(), canvas.getWidth()) / 20.0f;

        paint.setColor(Color.GREEN);
        paint.setStrokeWidth(6.0f);
        paint.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(center_x, center_y, radius_big, paint);

        paint.setStyle(Paint.Style.FILL);
        canvas.drawCircle(center_x + pos_x, center_y + pos_y, radius_small, paint);

        paint.setColor(Color.RED);
        paint.setStrokeWidth(2.0f);
        paint.setStyle(Paint.Style.STROKE);

        if ((acc_tab != null) && (acc_tab.length > 0)) {
            canvas.drawLines(acc_tab, 0, acc_tab.length / 4, paint);
        }
    }
}
