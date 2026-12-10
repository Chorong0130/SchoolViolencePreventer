package com.example.schoolviolencepreventer.model;

import java.util.Map;

public class ScenarioManager {
    public static final String END_KEY = "end";
    private static final String START_KEY = "start";

    private Map<String, Scenario> scenarioMap;
    private String currentKey = START_KEY;

    public ScenarioManager(String violenceType) {
        this.scenarioMap = ScenarioMapProvider.getScenarioMap(violenceType);
    }

    public Scenario getCurrentScenario() {
        if (scenarioMap == null) {
            return null;
        }
        return scenarioMap.get(currentKey);
    }

    public boolean isEnd() {
        return END_KEY.equals(currentKey);
    }

    public void moveToNext(int choiceIndex) {
        Scenario current = getCurrentScenario();
        if (current == null || current.getChoices() == null
                || choiceIndex < 0 || choiceIndex >= current.getChoices().size()) {
            currentKey = END_KEY;
            return;
        }

        String nextKey = current.getChoices().get(choiceIndex).getNextId();
        // 다음 장면이 시나리오 맵에 없으면(아직 작성하지 않은 분기) 크래시 대신 종료로 처리
        currentKey = (nextKey != null && !nextKey.isEmpty() && scenarioMap.containsKey(nextKey))
                ? nextKey
                : END_KEY;
    }

    public void reset() {
        currentKey = START_KEY;
    }
}
