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
                                new Choice("미안하다고 다시 돈을 준다", "4A2-1"),
                                new Choice("'그런 말은 상처야'라고 대꾸한다", "4A2-2")
                        )
                ));
                map.put("4A2-1", new Scenario(
                        "민재는 '그래~ 역시 줄 줄 알았어'라며 익숙하게 돈을 챙긴다.\n" +
                                "이후 더 자주, 더 큰 금액을 요구한다.\n",
                        Arrays.asList(
                                new Choice("'거절 못하는 사람'으로 찍힘", "엔딩K")
                        )
                ));
                map.put("엔딩K", new Scenario(
                        "반복적인 금전 요구와 심리적 부담 속에서 지쳐감\n",
                        Collections.emptyList()
                ));
                map.put("4A2-2", new Scenario(
                        "민재는 어색하게 웃으며 상황을 넘기고는 당분간 접근하지 않는다. 대신 다른 친구에게 접근한다.\n",
                        Arrays.asList(
                                new Choice("직접적인 피해는 줄었지만, 친구들 사이에서 ‘정 없는 애’ 이미지 형성", "엔딩L")
                        )
                ));
                map.put("엔딩L", new Scenario(
                        "친구들이 은근히 따돌리며 조심스러운 관계가 유지됨\n",
                        Collections.emptyList()
                ));
                // 2B: 거절
                map.put("2B", new Scenario(
                        "민재는 말 없이 돌아간다. 하지만 이후 복도에서 일부러 어깨를 치거나 째려본다.",
                        Arrays.asList(
                                new Choice("무시한다", "3B1"),
                                new Choice("'왜 이래?'라고 따진다", "3B2")
                        )
                ));

// 3B1: 무시
                map.put("3B1", new Scenario(
                        "민재는 조용히 당신 뒷담을 퍼뜨린다. '지 돈밖에 모름.'",
                        Arrays.asList(
                                new Choice("계속 모른 척 한다", "4B1-1"),
                                new Choice("친구에게 고민을 털어놓는다", "4B1-2")
                        )
                ));

// 4B1-1: 계속 무시 → 엔딩E
                map.put("4B1-1", new Scenario(
                        "무시했지만 소문 피해 누적 – 혼자가 됨",
                        Collections.emptyList()
                ));

// 4B1-2: 친구에게 고민 → 엔딩F
                map.put("4B1-2", new Scenario(
                        "친구도 눈치 보며 피함 – 외톨이 됨",
                        Collections.emptyList()
                ));

// 3B2: 따짐
                map.put("3B2", new Scenario(
                        "민재가 불쾌한 표정을 짓는다. '야, 예민하게 굴지 마.'\n이후 교묘하게 험담을 돌림.",
                        Arrays.asList(
                                new Choice("담임에게 상황을 말한다", "4B2-1"),
                                new Choice("민재와 다시 대화를 시도한다", "4B2-2")
                        )
                ));

// 4B2-1: 담임에게 말함 → 엔딩M
                map.put("4B2-1", new Scenario(
                        "담임은 '그냥 친구끼리 다툼'이라며 넘김",
                        Collections.emptyList()
                ));

// 4B2-2: 민재와 재대화 → 엔딩N
                map.put("4B2-2", new Scenario(
                        "민재는 화해하는 척하며 다른 친구들에게 험담",
                        Collections.emptyList()
                ));

// 2C: 왜 너만 그러냐고 묻기
                map.put("2C", new Scenario(
                        "민재는 정색한다. '너도 친구한테 천 원 못 주냐?'",
                        Arrays.asList(
                                new Choice("'그럼 마지막으로 준다'고 말한다", "3C1"),
                                new Choice("'이런 거는 진짜 좀 불편해'라고 솔직히 말한다", "3C2")
                        )
                ));

// 3C1: 마지막으로 준다
                map.put("3C1", new Scenario(
                        "민재는 다음 날 또 온다. '진짜 마지막인데 이번엔 오천 원만'",
                        Arrays.asList(
                                new Choice("거절한다", "4C1-1"),
                                new Choice("또 준다", "4C1-2")
                        )
                ));

// 4C1-1: 거절 → 엔딩H
                map.put("4C1-1", new Scenario(
                        "거절하자 욕먹음 – 친구들과도 서먹",
                        Collections.emptyList()
                ));

// 4C1-2: 또 준다 → 엔딩G
                map.put("4C1-2", new Scenario(
                        "줘도 끝이 없음 – 갈취 루틴화",
                        Collections.emptyList()
                ));

// 3C2: 불편함 표현
                map.put("3C2", new Scenario(
                        "민재는 씩 웃으며 '됐어~ 너 되게 예민하다?'라며 뒷말",
                        Arrays.asList(
                                new Choice("담임에게 상황을 말해본다", "4C2-1"),
                                new Choice("다른 친구들에게 도와달라고 말한다", "4C2-2")
                        )
                ));

// 4C2-1: 담임에게 말함 → 엔딩I
                map.put("4C2-1", new Scenario(
                        "담임은 '사소한 오해'라며 무시",
                        Collections.emptyList()
                ));

// 4C2-2: 친구에게 도움 요청 → 엔딩J
                map.put("4C2-2", new Scenario(
                        "친구들은 '엮이기 싫다'며 모른 척",
                        Collections.emptyList()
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
