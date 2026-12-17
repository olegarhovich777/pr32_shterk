package com.example.pr32_shterk;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnLight = findViewById(R.id.btnLight);
        Button btnApprox = findViewById(R.id.btnApprox);
        Button btnShake = findViewById(R.id.btnShake);
        Button btnScale = findViewById(R.id.btnScale);
        Button btnCompass = findViewById(R.id.btnCompass);

        btnLight.setOnClickListener(v -> startActivity(new Intent(this, LightActivity.class)));
        btnApprox.setOnClickListener(v -> startActivity(new Intent(this, ApproximationActivity.class)));
        btnShake.setOnClickListener(v -> startActivity(new Intent(this, ShakingActivity.class)));
        btnScale.setOnClickListener(v -> startActivity(new Intent(this, ScaleActivity.class)));
        btnCompass.setOnClickListener(v -> startActivity(new Intent(this, CompassActivity.class)));
    }
}