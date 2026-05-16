package com.security.testgenerator;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ScoreActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_score);

        getWindow().getDecorView().setBackgroundColor(0xFF0A0E1A);

        int score    = getIntent().getIntExtra("score", 100);
        int critical = getIntent().getIntExtra("critical", 0);
        int high     = getIntent().getIntExtra("high", 0);
        int medium   = getIntent().getIntExtra("medium", 0);
        int low      = getIntent().getIntExtra("low", 0);

        TextView tvScore      = findViewById(R.id.tvScore);
        TextView tvScoreLabel = findViewById(R.id.tvScoreLabel);
        TextView tvCritical   = findViewById(R.id.tvCritical);
        TextView tvHigh       = findViewById(R.id.tvHigh);
        TextView tvMedium     = findViewById(R.id.tvMedium);
        TextView tvLow        = findViewById(R.id.tvLow);
        TextView tvAdvice     = findViewById(R.id.tvAdvice);
        LinearLayout btnBack  = findViewById(R.id.btnBack);

        tvScore.setText(String.valueOf(score));

        if (score >= 80) {
            tvScore.setTextColor(0xFF00E676);
            tvScoreLabel.setText("✅  BON");
            tvScoreLabel.setTextColor(0xFF00E676);
            tvAdvice.setText("Votre application est bien sécurisée.\nContinuez à surveiller les nouvelles vulnérabilités.");
        } else if (score >= 50) {
            tvScore.setTextColor(0xFFFFD600);
            tvScoreLabel.setText("⚠️  MOYEN");
            tvScoreLabel.setTextColor(0xFFFFD600);
            tvAdvice.setText("Des vulnérabilités moyennes détectées.\nCorrigez les failles HIGH en priorité.");
        } else {
            tvScore.setTextColor(0xFFFF1744);
            tvScoreLabel.setText("❌  CRITIQUE");
            tvScoreLabel.setTextColor(0xFFFF1744);
            tvAdvice.setText("Vulnérabilités critiques détectées !\nLe build est bloqué. Correction urgente requise.");
        }

        tvCritical.setText(String.valueOf(critical));
        tvHigh.setText(String.valueOf(high));
        tvMedium.setText(String.valueOf(medium));
        tvLow.setText(String.valueOf(low));

        btnBack.setOnClickListener(v -> finish());
    }

    public static int calculateScore(int critical, int high, int medium, int low) {
        int score = 100 - (critical * 25) - (high * 10) - (medium * 5) - (low * 2);
        return Math.max(0, score);
    }
}