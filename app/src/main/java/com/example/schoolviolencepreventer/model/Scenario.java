package com.example.schoolviolencepreventer.model;

import java.util.List;

public class Scenario {
    private final String text;          // 시나리오 본문
    private final List<Choice> choices; // 선택지 리스트

    public Scenario(String text, List<Choice> choices) {
        this.text = text;
        this.choices = choices;
    }

    public String getText() { return text; }
    public List<Choice> getChoices() { return choices; }

    public boolean isEnding() {
        return choices == null || choices.isEmpty();
    }
}
