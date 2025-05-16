package com.example.schoolviolencepreventer.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class ScenarioMapProvider {

    public static Map<String, Scenario> getScenarioMap(String violenceType) {
        Map<String, Scenario> map = new HashMap<>();

        switch (violenceType) {
            case "verbal":
                map.put("start", new Scenario(
                        "쉬는 시간, 같은 반 친구 서연이 내게 시비를 건다.\n“'야, 너 오늘 옷 그게 뭐냐? 완전 촌스럽다.'",
                        Arrays.asList(
                                new Choice("그냥 웃어넘긴다", "2A"),
                                new Choice("'그런 말 좀 상처야… 라고 말한다'", "2B"),
                                new Choice("'너는 남 얘기 왜 그렇게 막 해?' 라고 따진다", "2C")
                        )
                ));

                map.put("2A", new Scenario(
                        "서연은 웃으며 '넌 진짜 순해, 재밌어' 라고 말한다.\n다음 날, '다시 이번엔 머리가 왜 그래?' 라고 말한다.",
                        Arrays.asList(
                                new Choice("또 웃어넘긴다", "3A1"),
                                new Choice("'계속 그러면 기분 나빠' 라고 말한다", "3A2")
                        )
                ));

                map.put("3A1", new Scenario(
                        "이젠 서연이 다른 친구들 앞에서도 '얘는 뭐라 해도 아무 말도 안 함' 이라고 한다.",
                        Arrays.asList(
                                new Choice("무시하고 계속 참는다", "4A1-1"),
                                new Choice("친구에게 고민을 말한다", "4A1-2")
                        )
                ));

                map.put("4A1-1", new Scenario(
                        "서연은 수진을 계속 놀리며, '얘는 진짜 자기표현 못 해' 라고 조롱한다.",
                        Collections.singletonList(
                                new Choice("계속 무시한다", "엔딩1")
                        )
                ));

                map.put("4A1-2", new Scenario(
                        "친구는 '그런 일은 선생님께 말해야 해' 라고 조언해준다.\n수진은 결국 용기를 내어 담임 선생님께 상황을 이야기한다.",
                        Collections.singletonList(
                                new Choice("선생님의 개입으로 문제가 해결되었다", "엔딩2")
                        )
                ));

                map.put("2B", new Scenario(
                        "서연은 조금 당황하더니, '아, 미안... 그냥 장난이었어' 라고 말한다.",
                        Collections.singletonList(
                                new Choice("상황이 완화되었다", "엔딩2")
                        )
                ));

                map.put("2C", new Scenario(
                        "서연은 '뭐래? 웃자고 한 소리를 왜 이렇게 진지하게 받아들이냐?' 라며 분위기가 싸해진다.",
                        Collections.singletonList(
                                new Choice("이후 서연과의 관계는 어색해졌지만, 다시는 그러지 않았다", "엔딩3")
                        )
                ));

                map.put("3A2", new Scenario(
                        "서연은 조금 멈칫하더니, 장난이었는데 너무 예민하게 굴지 마라고 말한다.",
                        Collections.singletonList(
                                new Choice("불편한 감정이 남았다", "엔딩3")
                        )
                ));

                map.put("엔딩1", new Scenario(
                        "문제를 계속 참았지만, 내 마음은 점점 지쳐갔다. \n자기표현의 중요성을 느끼게 되었다.",
                        Collections.emptyList()
                ));

                map.put("엔딩2", new Scenario(
                        "적절한 대응으로 상황이 나아졌다. \n자신의 감정을 표현하는 것이 관계를 개선하는 데 도움이 되었다.",
                        Collections.emptyList()
                ));

                map.put("엔딩3", new Scenario(
                        "표현은 했지만 관계는 멀어졌다. \n하지만 내 감정을 지킨 것만으로도 의미 있었다.",
                        Collections.emptyList()
                ));
                break;

            case "extortion":
                map.put("start", new Scenario(
                        "쉬는 시간, 민재가 조용히 다가와 말한다.\n'야, 천 원만 빌려주라. 매점 좀 갔다 오게.'",
                        Arrays.asList(
                                new Choice("그냥 준다", "2A"),
                                new Choice("'지금 돈 없어' 라며 거절한다", "2B"),
                                new Choice("'맨날 왜 너만 없어?' 라고 물어본다", "2C")
                        )
                ));
                map.put("2A", new Scenario(
                        "민재는 웃으며 '역시 넌 착해~' 라고 한다.\n다음 날, 또 다가온다.",
                        Arrays.asList(
                                new Choice("또 그냥 준다", "3A1"),
                                new Choice("'계속 그러면 곤란해' 라고 말한다", "3A2")
                        )
                ));
                map.put("3A1", new Scenario(
                        "이젠 민재가 친구들과 와서 '쟤한테 물어보면 됨'이라고 한다.\n",
                        Arrays.asList(
                                new Choice("무서워서 계속 준다", "4A1-1"),
                                new Choice("다른 친구에게 도와달라고 말한다", "4A1-2")
                        )
                ));
                map.put("4A1-1", new Scenario(
                        "민재는 '너 돈 많네' 하며 오천 원, 만 원 요구로 금액이 늘어난다.\n",
                        Arrays.asList(
                                new Choice("결국 부모님께 말한다", "엔딩A"),
                                new Choice("계속 아무 말도 못하고 돈을 준다", "엔딩B")
                        )
                ));
                map.put("엔딩A", new Scenario(
                        "부모가 항의했지만 학교는 ‘애들끼리 일’이라며 넘김.\n",
                        Collections.emptyList()
                ));
                map.put("엔딩B", new Scenario(
                        "계속 금전 갈취 → 결국 전학\n",
                        Collections.emptyList()
                ));
                map.put("4A1-2", new Scenario(
                        "친구는 '쟤 원래 그래. 너도 걸렸네'라며 외면함.\n",
                        Arrays.asList(
                                new Choice("담임 선생님께 말한다", "엔딩C"),
                                new Choice("조용히 피하고 도망 다닌다", "엔딩D")
                        )
                ));
                map.put("엔딩C", new Scenario(
                        "담임은 장난으로 넘김 – 민재는 더 당당해짐\n",
                        Collections.emptyList()
                ));
                map.put("엔딩D", new Scenario(
                        "피하기만 하다 친구들과도 멀어짐\n",
                        Collections.emptyList()
                ));
                map.put("3A2", new Scenario(
                        "민재는 얼굴이 굳는다. '알겠어. 너 진짜 쪼잔하다?'\n",
                        Arrays.asList(
                                new Choice("미안하다고 다시 돈을 준다", "엔딩 미정"),
                                new Choice("'그런 말은 상처야'라고 대꾸한다", "엔딩 미정")
                        )
                ));
                break;

            case "physical":
                // 신체폭력 시나리오 추가 예정
                break;

            case "bullying":
                // 따돌림 시나리오 추가 예정
                break;

            default:
                // default 처리: 빈 맵 반환
                break;
        }

        return map;
    }
}
