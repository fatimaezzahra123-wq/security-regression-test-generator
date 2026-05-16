package com.security.testgenerator;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class FindingInputActivity extends AppCompatActivity {

    private EditText etFinding;
    private Spinner spinnerCategory;
    private LinearLayout btnGenerate;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_finding_input);

        getWindow().getDecorView().setBackgroundColor(0xFF0A0E1A);

        etFinding       = findViewById(R.id.etFinding);
        spinnerCategory = findViewById(R.id.spinnerCategory);
        btnGenerate     = findViewById(R.id.btnGenerate);
        progressBar     = findViewById(R.id.progressBar);

        String[] categories = {
                "Permissions", "Cleartext / Secrets",
                "Exported Components", "Logs", "SQL Injection",
                "Insecure Storage", "Other"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, categories
        );
        spinnerCategory.setAdapter(adapter);

        btnGenerate.setOnClickListener(v -> {
            String finding = etFinding.getText().toString().trim();
            if (finding.isEmpty()) {
                Toast.makeText(this, "Décris la vulnérabilité d'abord !", Toast.LENGTH_SHORT).show();
                return;
            }
            String category = spinnerCategory.getSelectedItem().toString();
            generateTest(finding, category);
        });
    }

    private void generateTest(String finding, String category) {
        btnGenerate.setEnabled(false);
        progressBar.setVisibility(View.VISIBLE);

        String prompt = buildPrompt(finding, category);

        new Thread(() -> {
            String result = ApiService.callClaude(prompt);
            runOnUiThread(() -> {
                progressBar.setVisibility(View.GONE);
                btnGenerate.setEnabled(true);
                if (result != null) {
                    Intent intent = new Intent(this, TestResultActivity.class);
                    intent.putExtra("test_code", result);
                    intent.putExtra("finding", finding);
                    intent.putExtra("category", category);
                    startActivity(intent);
                } else {
                    Toast.makeText(this, "Erreur API. Mets ta clé dans ApiService.java", Toast.LENGTH_LONG).show();
                }
            });
        }).start();
    }

    private String buildPrompt(String finding, String category) {
        return "Tu es un expert en sécurité Android. " +
                "Génère un test JUnit en Java pour empêcher le retour de cette vulnérabilité.\n\n" +
                "Catégorie : " + category + "\n" +
                "Vulnérabilité : " + finding + "\n\n" +
                "Réponds UNIQUEMENT avec le code Java du test, sans explication. " +
                "Le test doit être complet avec les imports nécessaires.";
    }
}