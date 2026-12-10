//ViolenceTypeActivity.java
package com.example.schoolviolencepreventer.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

import com.example.schoolviolencepreventer.R;

public class ViolenceTypeActivity extends AppCompatActivity {

    Button btnVerbal, btnCyber, btnPhysical, btnBullying;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_violence_type);

        btnVerbal = findViewById(R.id.btnVerbal);
        btnCyber = findViewById(R.id.btnExtortion);
        btnPhysical = findViewById(R.id.btnPhysical);
        btnBullying = findViewById(R.id.btnBullying);

        View.OnClickListener listener = v -> {
            String type = "";

            int id = v.getId();
            if (id == R.id.btnVerbal) {
                type = "verbal"; //ID 값이 verbal 인 경우
            } else if (id == R.id.btnExtortion) {
                type = "extortion"; //ID 값이 extortion 인 경우
            } else if (id == R.id.btnPhysical) {
                type = "physical"; //ID 값이 physical 인 경우
            } else if (id == R.id.btnBullying) {
                type = "bullying"; //ID 값이 bullying 인 경우
            }

            Intent intent = new Intent(ViolenceTypeActivity.this, ScenarioActivity.class);
            intent.putExtra("VIOLENCE_TYPE", type);
            startActivity(intent);
        };

        btnVerbal.setOnClickListener(listener);
        btnCyber.setOnClickListener(listener);
        btnPhysical.setOnClickListener(listener);

        // 따돌림은 시나리오를 작성하기 전까지 선택할 수 없게 둔다
        btnBullying.setEnabled(false);
        btnBullying.setAlpha(0.4f);
        btnBullying.setText(R.string.bullying_coming_soon);
    }
}