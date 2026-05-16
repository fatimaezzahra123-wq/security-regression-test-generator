package com.security.testgenerator;

import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class CiStatusActivity extends AppCompatActivity {

    private TextView tvStatus, tvFindingLabel, tvBuildDetail;
    private ProgressBar progressPipeline;
    private LinearLayout layoutSteps, tvBuildResult, btnRunPipeline;

    private final String[] STEP_LABELS = {
            "📥  Checkout du code",
            "🔨  Build APK",
            "🧪  Run security tests",
            "🔒  Vérification permissions",
            "🔍  Scan secrets / cleartext",
            "🚀  Deploy"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ci_status);

        getWindow().getDecorView().setBackgroundColor(0xFF0A0E1A);

        tvStatus         = findViewById(R.id.tvStatus);
        tvFindingLabel   = findViewById(R.id.tvFindingLabel);
        tvBuildDetail    = findViewById(R.id.tvBuildDetail);
        progressPipeline = findViewById(R.id.progressPipeline);
        layoutSteps      = findViewById(R.id.layoutSteps);
        tvBuildResult    = findViewById(R.id.tvBuildResult);
        btnRunPipeline   = findViewById(R.id.btnRunPipeline);

        String finding = getIntent().getStringExtra("finding");
        if (finding != null && !finding.isEmpty()) {
            tvFindingLabel.setText("Finding : " + finding);
        } else {
            tvFindingLabel.setText("Simulation du pipeline CI/CD");
        }

        btnRunPipeline.setOnClickListener(v -> simulatePipeline());
    }

    private void simulatePipeline() {
        btnRunPipeline.setEnabled(false);
        layoutSteps.removeAllViews();
        tvStatus.setText("⏳  ANALYSE EN COURS...");
        tvStatus.setTextColor(0xFF4FC3F7);
        tvBuildResult.setVisibility(View.GONE);
        progressPipeline.setVisibility(View.VISIBLE);

        Handler handler = new Handler();
        int delay = 0;

        for (int i = 0; i < STEP_LABELS.length; i++) {
            final int index = i;
            delay += 900;
            handler.postDelayed(() -> addStep(index), delay);
        }

        handler.postDelayed(() -> {
            progressPipeline.setVisibility(View.GONE);
            tvStatus.setText("❌  BUILD BLOQUÉ");
            tvStatus.setTextColor(0xFFFF1744);
            tvBuildResult.setVisibility(View.VISIBLE);
            tvBuildDetail.setText(
                    "Test échoué : tokenShouldNotAppearInLogs\n\n" +
                            "→ Vulnérabilité détectée à la ligne 47\n\n" +
                            "Le déploiement est bloqué automatiquement.\n" +
                            "Corrige le code et relance le pipeline."
            );
            btnRunPipeline.setEnabled(true);
        }, delay + 700);
    }

    private void addStep(int index) {
        TextView tv = new TextView(this);
        tv.setPadding(8, 14, 8, 14);
        tv.setTextSize(13f);

        if (index < 2) {
            tv.setText("✅  " + STEP_LABELS[index] + "   PASS");
            tv.setTextColor(0xFF00E676);
        } else if (index == 2) {
            tv.setText("❌  " + STEP_LABELS[index] + "   FAIL");
            tv.setTextColor(0xFFFF1744);
        } else {
            tv.setText("⏭  " + STEP_LABELS[index] + "   skipped");
            tv.setTextColor(0xFF37474F);
        }

        layoutSteps.addView(tv);

        View line = new View(this);
        LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, 1
        );
        line.setLayoutParams(p);
        line.setBackgroundColor(0xFF1C2A3A);
        layoutSteps.addView(line);
    }
}