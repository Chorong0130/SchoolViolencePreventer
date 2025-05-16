package com.example.schoolviolencepreventer.model;

public class Choice {
    private final String text;    // 버튼에 표시할 텍스트
    private final String nextId;  // 다음 시나리오 ID (null이면 종료)

    public Choice(String text, String nextId) {
        this.text = text;
        this.nextId = nextId;
    }

    public String getText() { return text; }
    public String getNextId() { return nextId; }
}
