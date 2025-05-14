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
        if (current == null) {
            currentKey = END_KEY;
            return;
        }

        String nextKey = null;
        if (choiceIndex == 1) nextKey = current.next1Key;
        else if (choiceIndex == 2) nextKey = current.next2Key;
        else if (choiceIndex == 3) nextKey = current.next3Key;

        currentKey = (nextKey != null && !nextKey.isEmpty()) ? nextKey : END_KEY;
    }

    public void reset() {
        currentKey = "start";
    }
}
