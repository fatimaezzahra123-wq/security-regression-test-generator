package com.security.testgenerator;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class TestResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_test_result);

        getWindow().getDecorView().setBackgroundColor(0xFF0A0E1A);

        String testCode  = getIntent().getStringExtra("test_code");
        String finding   = getIntent().getStringExtra("finding");
        String category  = getIntent().getStringExtra("category");

        TextView tvFinding       = findViewById(R.id.tvFinding);
        TextView tvCategory      = findViewById(R.id.tvCategory);
        TextView tvTestCode      = findViewById(R.id.tvTestCode);
        LinearLayout btnCopy     = findViewById(R.id.btnCopy);
        LinearLayout btnCiStatus = findViewById(R.id.btnCiStatus);

        tvFinding.setText(finding);
        tvCategory.setText("● " + category.toUpperCase());
        tvTestCode.setText(testCode);

        btnCopy.setOnClickListener(v -> {
            ClipboardManager clipboard = (ClipboardManager)
                    getSystemService(Context.CLIPBOARD_SERVICE);
            ClipData clip = ClipData.newPlainText("test_code", testCode);
            clipboard.setPrimaryClip(clip);
            Toast.makeText(this, "✅ Code copié !", Toast.LENGTH_SHORT).show();
        });

        btnCiStatus.setOnClickListener(v -> {
            Intent intent = new Intent(this, CiStatusActivity.class);
            intent.putExtra("finding", finding);
            intent.putExtra("category", category);
            startActivity(intent);
        });
    }
}