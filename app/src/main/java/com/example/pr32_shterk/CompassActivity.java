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

public class CompassActivity extends AppCompatActivity implements SensorEventListener {

    private SensorManager manager;
    private Sensor accel, mag;
    private TextView valueText, statusText;

    private final float[] gravity = new float[3];
    private final float[] geomagnetic = new float[3];
    private final float[] R = new float[9];
    private final float[] I = new float[9];
    private final float[] orientation = new float[3];

    private boolean hasGravity = false, hasMag = false;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_compass);

        valueText = findViewById(R.id.valueText);
        statusText = findViewById(R.id.statusText);

        manager = (SensorManager) getSystemService(Context.SENSOR_SERVICE);
        accel = manager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER);
        mag = manager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD);

        if (accel == null || mag == null) {
            statusText.setText("Для компаса нужны акселерометр и магнитометр");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (accel != null) {
            manager.registerListener(this, accel, SensorManager.SENSOR_DELAY_UI);
        }
        if (mag != null) {
            manager.registerListener(this, mag, SensorManager.SENSOR_DELAY_UI);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        manager.unregisterListener(this);
    }

    @Override
    public void onSensorChanged(SensorEvent e) {
        if (e.sensor.getType() == Sensor.TYPE_ACCELEROMETER) {
            System.arraycopy(e.values, 0, gravity, 0, 3);
            hasGravity = true;
        }
        if (e.sensor.getType() == Sensor.TYPE_MAGNETIC_FIELD) {
            System.arraycopy(e.values, 0, geomagnetic, 0, 3);
            hasMag = true;
        }

        if (hasGravity && hasMag
                && SensorManager.getRotationMatrix(R, I, gravity, geomagnetic)) {

            SensorManager.getOrientation(R, orientation);
            float azimuth = (float) Math.toDegrees(orientation[0]);
            if (azimuth < 0) azimuth += 360;

            valueText.setText(String.format(Locale.getDefault(),
                    "Азимут: %.0f°", azimuth));

            String[] dirs = {"С", "СВ", "В", "ЮВ", "Ю", "ЮЗ", "З", "СЗ"};
            statusText.setText("Направление: " + dirs[(int) ((azimuth + 22.5) / 45) % 8]);
        }
    }

    @Override
    public void onAccuracyChanged(Sensor s, int a) {}
}