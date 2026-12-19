package com.example.wykres;

import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;

public class MyOwnListener implements SensorEventListener {
    float previous[] = {0.0f, 0.0f, 0.0f};
    float alpha = 0.1f;
    boolean isFirstTime = true;

    MyConnector connector = null;

    public MyOwnListener(MyConnector c) {
        connector = c;
    }

    @Override
    public void onSensorChanged(SensorEvent sensorEvent) {
        if (isFirstTime) {
            previous[0] = sensorEvent.values[0];
            previous[1] = sensorEvent.values[1];
            previous[2] = sensorEvent.values[2];
            isFirstTime = false;
        } else {
            previous[0] = alpha * sensorEvent.values[0] + (1.0f - alpha) * previous[0];
            previous[1] = alpha * sensorEvent.values[1] + (1.0f - alpha) * previous[1];
            previous[2] = alpha * sensorEvent.values[2] + (1.0f - alpha) * previous[2];
        }

        float accel[] = new float[3];
        accel[0] = sensorEvent.values[0] - previous[0];
        accel[1] = sensorEvent.values[1] - previous[1];
        accel[2] = sensorEvent.values[2] - previous[2];

        float m = (float) Math.sqrt(accel[0]*accel[0] + accel[1]*accel[1] + accel[2]*accel[2]);

        if (connector != null) {
            connector.addPoint(accel[0]);
        }
    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }
}
