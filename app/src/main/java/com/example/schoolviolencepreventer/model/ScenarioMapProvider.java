package com.example.schoolviolencepreventer.model;

import java.util.HashMap;
import java.util.Map;

public class ScenarioMapProvider {

    public static Map<String, Scenario> getScenarioMap(String violenceType) {
        Map<String, Scenario> map = new HashMap<>();

        switch (violenceType) {
            case "verbal":
                map.put("start", new Scenario(
                        "쉬는 시간, 같은 반 친구 서연이 수진에게 말한다.\n“야, 너 오늘 옷 그게 뭐냐? 완전 촌스럽다.”",
                        "1. 그냥 웃어넘긴다",
                        "2. 그런 말 좀 상처야…”라고 말한다",
                        "3. “너는 남 얘기 왜 그렇게 막 해?”라고 따진다",
                        "2A", "2B", "3A"
                ));
                map.put("2A", new Scenario(
                        "서연은 웃으며 “넌 진짜 순해, 재밌어”라고 말한다.\n다음 날, 다시 수진을 향해 “이번엔 머리가 왜 그래?”라고 말한다.",
                        "1. 또 웃어넘긴다",
                        "2. 계속 그러면 기분 나빠”라고 말한다",
                        null,
                        "3A1", "3A2", null
                ));
                // ... 다른 verbal 시나리오 추가 ...
                break;

            case "cyber":
                // 사이버 폭력 시나리오들 추가
                break;

            case "physical":
                // 신체 폭력 시나리오들 추가
                break;

            case "bullying":
                // 따돌림 시나리오들 추가
                break;
        }

        return map;
    }
}
