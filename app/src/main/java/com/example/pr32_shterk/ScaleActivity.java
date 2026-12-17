package com.example.pr32_shterk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class ScaleActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager manager;
    private Sensor sensor;
    private TextView valueText, statusText;

    private float zeroX = 0, zeroY = 0;
    private boolean calibrated = false;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_scale);

        valueText = findViewById(R.id.valueText);
        statusText = findViewById(R.id.statusText);

        Button calibrate = findViewById(R.id.calibrateButton);
        calibrate.setOnClickListener(v -> calibrated = false);

        manager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        sensor = manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);

        if (sensor == null) {
            statusText.setText("Акселерометр отсутствует");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (sensor != null) {
            manager.registerListener(this, sensor, SensorManager.SENSOR_DELAY_UI);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        manager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent e) {
        double angleX = Math.toDegrees(Math.atan2(e.values[1], e.values[2]));
        double angleY = Math.toDegrees(Math.atan2(
                -e.values[0],
                Math.sqrt(e.values[1] * e.values[1] + e.values[2] * e.values[2])));

        if (!calibrated) {
            zeroX = (float) angleX;
            zeroY = (float) angleY;
            calibrated = true;
        }

        angleX -= zeroX;
        angleY -= zeroY;

        valueText.setText(String.format(Locale.getDefault(),
                "X: %.1f°\nY: %.1f°", angleX, angleY));

        statusText.setText(
                Math.abs(angleX) < 2 && Math.abs(angleY) < 2
                        ? "Ровно"
                        : "Есть наклон");
    }

    @Override
    public void onAccuracyChanged(Sensor s, int a) {}
}