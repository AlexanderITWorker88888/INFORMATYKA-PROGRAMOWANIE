package com.example.wykres;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.SurfaceView;

import java.util.Arrays;

public class MyOwnSurfaceView extends SurfaceView implements MyConnector {

    int xPos = 0;
    float []tablePoints = null;

    private void init() {
        setWillNotDraw(false);
    }

    public MyOwnSurfaceView(Context context) {
        super(context);
        init();
    }

    public MyOwnSurfaceView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public MyOwnSurfaceView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    public MyOwnSurfaceView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        init();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        if ((tablePoints == null) || (tablePoints.length == 0)) {
            tablePoints = new float[getWidth()];
            Arrays.fill(tablePoints, 0.0f);
        }

        canvas.drawRGB(255, 255, 255);

        Paint p = new Paint();

        p.setColor(Color.BLACK);
        p.setStyle(Paint.Style.STROKE);
        p.setStrokeWidth(5.0f);

        for (int x = 0; x < tablePoints.length-1; x++) {
            canvas.drawLine(
                    (float) x,
                    (float) ((getHeight() / 2.0) - (tablePoints[x]*100.0f)),
                    (float) x+1,
                    (float) ((getHeight() / 2.0) - (tablePoints[x+1]*100.0f)),
                    p);
        }
    }

    @Override
    public void addPoint(float x) {
        if ((tablePoints == null) || (tablePoints.length == 0)) {
            return;
        }

        tablePoints[xPos++] = x;
        if (xPos >= tablePoints.length) {
            xPos = 0;
        }
        invalidate();
        Log.i("Draw", "!!!");
    }
}
