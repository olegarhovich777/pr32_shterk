package com.example.pr32_shterk;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class LightActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager manager;
    private Sensor light;
    private TextView valueText, statusText;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_light);

        valueText = findViewById(R.id.valueText);
        statusText = findViewById(R.id.statusText);

        manager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        light = manager.getDefaultSensor(Sensor.TYPE_LIGHT);

        if (light == null) {
            statusText.setText("Датчик освещённости отсутствует");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (light != null) {
            manager.registerListener(this, light, SensorManager.SENSOR_DELAY_NORMAL);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        manager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent e) {
        float lux = e.values[0];
        valueText.setText(String.format(Locale.getDefault(), "%.1f lx", lux));

        if (lux < 10) statusText.setText("Темно");
        else if (lux < 100) statusText.setText("Недостаточно света");
        else if (lux < 500) statusText.setText("Нормальное освещение");
        else statusText.setText("Ярко");
    }

    @Override
    public void onAccuracyChanged(Sensor s, int accuracy) {}
}