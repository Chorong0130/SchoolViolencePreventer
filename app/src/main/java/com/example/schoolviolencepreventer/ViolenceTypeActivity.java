package com.example.schoolviolencepreventer;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class ViolenceTypeActivity extends AppCompatActivity {

    Button btnVerbal, btnCyber, btnPhysical, btnBullying;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_violence_type);

        btnVerbal = findViewById(R.id.btnVerbal);
        btnCyber = findViewById(R.id.btnCyber);
        btnPhysical = findViewById(R.id.btnPhysical);
        btnBullying = findViewById(R.id.btnBullying);

        View.OnClickListener listener = v -> {
            String type = "";

            int id = v.getId();
            if (id == R.id.btnVerbal) {
                type = "verbal";
            } else if (id == R.id.btnCyber) {
                type = "cyber";
            } else if (id == R.id.btnPhysical) {
                type = "physical";
            } else if (id == R.id.btnBullying) {
                type = "bullying";
            }

            Intent intent = new Intent(ViolenceTypeActivity.this, ScenarioActivity.class);
            intent.putExtra("VIOLENCE_TYPE", type);
            startActivity(intent);
        };


        btnVerbal.setOnClickListener(listener);
        btnCyber.setOnClickListener(listener);
        btnPhysical.setOnClickListener(listener);
        btnBullying.setOnClickListener(listener);
    }
}