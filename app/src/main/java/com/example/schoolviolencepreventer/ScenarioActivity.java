package com.example.schoolviolencepreventer;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ScenarioActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scenario);  // layout 파일도 곧 만들 거야

        String type = getIntent().getStringExtra("VIOLENCE_TYPE");

        TextView textView = findViewById(R.id.scenarioText);
        textView.setText("선택한 유형: " + type);
    }
}
