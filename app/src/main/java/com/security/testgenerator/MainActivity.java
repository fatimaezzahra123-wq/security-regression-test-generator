package com.security.testgenerator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        getWindow().getDecorView().setBackgroundColor(0xFF0A0E1A);

        LinearLayout btnNewFinding = findViewById(R.id.btnNewFinding);
        LinearLayout btnCiStatus   = findViewById(R.id.btnCiStatus);
        TextView tvVersion         = findViewById(R.id.tvVersion);

        tvVersion.setText("Security Regression Test Generator v1.0");

        btnNewFinding.setOnClickListener(v ->
                startActivity(new Intent(this, FindingInputActivity.class))
        );

        btnCiStatus.setOnClickListener(v ->
                startActivity(new Intent(this, CiStatusActivity.class))
        );
    }
}