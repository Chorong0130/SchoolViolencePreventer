package com.example.schoolviolencepreventer.model;

import java.util.Map;

public class ScenarioManager {
    public static final String END_KEY = "end";

    private Map<String, Scenario> scenarioMap;
    private String currentKey = "start";

    public ScenarioManager(String violenceType) {
        this.scenarioMap = ScenarioMapProvider.getScenarioMap(violenceType);
    }

    public Scenario getCurrentScenario() {
        return scenarioMap.get(currentKey);
    }

    public boolean isEnd() {
        return END_KEY.equals(currentKey);
    }

    public void moveToNext(int choiceIndex) {
        Scenario current = getCurrentScenario();
        if (current == null || current.getChoices() == null || choiceIndex < 0 || choiceIndex >= current.getChoices().size()) {
            currentKey = END_KEY;
            return;
        }

        String nextKey = current.getChoices().get(choiceIndex).getNextId();
        currentKey = (nextKey != null && !nextKey.isEmpty()) ? nextKey : END_KEY;
    }

    public void reset() {
        currentKey = "start";
    }
}
