package com.example.schoolviolencepreventer.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.schoolviolencepreventer.R;
import com.example.schoolviolencepreventer.model.Scenario;
import com.example.schoolviolencepreventer.model.ScenarioManager;

public class ScenarioActivity extends AppCompatActivity {

    private TextView scenarioText;
    private Button choice1Btn, choice2Btn, choice3Btn;

    private ScenarioManager scenarioManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scenario);

        scenarioText = findViewById(R.id.scenarioText);
        choice1Btn = findViewById(R.id.choice1Btn);
        choice2Btn = findViewById(R.id.choice2Btn);
        choice3Btn = findViewById(R.id.choice3Btn);

        String type = getIntent().getStringExtra("VIOLENCE_TYPE");
        scenarioManager = new ScenarioManager(type);

        setListeners();
        updateUI();
    }

    private void setListeners() {
        choice1Btn.setOnClickListener(v -> handleChoice(0));
        choice2Btn.setOnClickListener(v -> handleChoice(1));
        choice3Btn.setOnClickListener(v -> handleChoice(2));
    }

    private void handleChoice(int index) {
        if (choice1Btn.getText().equals("처음으로 돌아가기")) {
            scenarioManager.reset();
        } else {
            scenarioManager.moveToNext(index);
        }
        updateUI();
    }

    private void updateUI() {
        if (scenarioManager.isEnd()) {
            scenarioText.setText("시나리오가 종료되었습니다.\n처음으로 돌아가시겠습니까?");
            choice1Btn.setText("처음으로 돌아가기");
            choice1Btn.setVisibility(View.VISIBLE);
            choice2Btn.setVisibility(View.GONE);
            choice3Btn.setVisibility(View.GONE);
        } else {
            Scenario scenario = scenarioManager.getCurrentScenario();
            scenarioText.setText(scenario.getText());

            int size = scenario.getChoices().size();
            setButton(choice1Btn, size > 0 ? scenario.getChoices().get(0).getText() : null);
            setButton(choice2Btn, size > 1 ? scenario.getChoices().get(1).getText() : null);
            setButton(choice3Btn, size > 2 ? scenario.getChoices().get(2).getText() : null);
        }
    }

    private void setButton(Button button, String text) {
        if (text != null && !text.isEmpty()) {
            button.setText(text);
            button.setVisibility(View.VISIBLE);
        } else {
            button.setVisibility(View.GONE);
        }
    }
}
