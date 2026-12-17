package com.example.pr32_shterk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ApproximationActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager manager;
    private Sensor proximity;
    private TextView valueText, statusText;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_approximation);

        valueText = findViewById(R.id.valueText);
        statusText = findViewById(R.id.statusText);

        manager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        proximity = manager.getDefaultSensor(Sensor.TYPE_PROXIMITY);

        if (proximity == null) {
            statusText.setText("Датчик приближения отсутствует");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (proximity != null) {
            manager.registerListener(this, proximity, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        manager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent e) {
        float distance = e.values[0];
        valueText.setText("Значение: " + distance);

        float nearLimit = proximity.getMaximumRange();
        if (distance < nearLimit) {
            statusText.setText("Объект рядом");
        } else {
            statusText.setText("Объект далеко");
        }
    }

    @Override
    public void onAccuracyChanged(Sensor s, int a) {}
}