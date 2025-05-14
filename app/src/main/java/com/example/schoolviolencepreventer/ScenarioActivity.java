package com.example.schoolviolencepreventer;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Map;

public class ScenarioActivity extends AppCompatActivity {

    TextView scenarioText;
    Button choice1Btn, choice2Btn, choice3Btn;
    String currentKey = "start";
    private static final String END_KEY = "end";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_scenario);

        scenarioText = findViewById(R.id.scenarioText);
        choice1Btn = findViewById(R.id.choice1Btn);
        choice2Btn = findViewById(R.id.choice2Btn);
        choice3Btn = findViewById(R.id.choice3Btn);

        showScenario(currentKey);

        choice1Btn.setOnClickListener(v -> {
            if ("처음으로 돌아가기".contentEquals(choice1Btn.getText())) {
                currentKey = "start";
                showScenario(currentKey);
            } else {
                handleChoice(1);
            }
        });

        choice2Btn.setOnClickListener(v -> handleChoice(2));
        choice3Btn.setOnClickListener(v -> handleChoice(3));
    }

    private void handleChoice(int choiceNumber) {
        Scenario scenario = ScenarioData.scenarioMap.get(currentKey);
        if (scenario != null) {
            String nextKey = null;
            switch (choiceNumber) {
                case 1: nextKey = scenario.next1Key; break;
                case 2: nextKey = scenario.next2Key; break;
                case 3: nextKey = scenario.next3Key; break;
            }
            currentKey = (nextKey != null && !nextKey.isEmpty()) ? nextKey : END_KEY;
        } else {
            currentKey = END_KEY;
        }
        showScenario(currentKey);
    }

    private void showScenario(String key) {
        if (END_KEY.equals(key)) {
            scenarioText.setText("시나리오가 종료되었습니다.\n처음으로 돌아가시겠습니까?");
            choice1Btn.setText("처음으로 돌아가기");
            choice1Btn.setVisibility(View.VISIBLE);
            choice2Btn.setVisibility(View.GONE);
            choice3Btn.setVisibility(View.GONE);
            return;
        }

        Scenario scenario = ScenarioData.scenarioMap.get(key);
        if (scenario != null) {
            scenarioText.setText(scenario.text != null ? scenario.text : "");

            // 선택지 1
            if (scenario.choice1Text != null && !scenario.choice1Text.isEmpty()) {
                choice1Btn.setText(scenario.choice1Text);
                choice1Btn.setVisibility(View.VISIBLE);
            } else {
                choice1Btn.setVisibility(View.GONE);
            }

            // 선택지 2
            if (scenario.choice2Text != null && !scenario.choice2Text.isEmpty()) {
                choice2Btn.setText(scenario.choice2Text);
                choice2Btn.setVisibility(View.VISIBLE);
            } else {
                choice2Btn.setVisibility(View.GONE);
            }

            // 선택지 3 (추가됨)
            if (scenario.choice3Text != null && !scenario.choice3Text.isEmpty()) {
                choice3Btn.setText(scenario.choice3Text);
                choice3Btn.setVisibility(View.VISIBLE);
            } else {
                choice3Btn.setVisibility(View.GONE);
            }

        } else {
            showScenario(END_KEY); // 데이터 없음 → 종료 처리
        }
    }
}
