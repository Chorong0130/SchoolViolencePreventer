<div align="center">

# 🚸 SchoolViolencePreventer

**분기형 시나리오로 학교폭력을 직접 겪어 보는 Android 앱**

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white)
![Android](https://img.shields.io/badge/Android-34A853?style=flat-square&logo=android&logoColor=white)
![Material Components](https://img.shields.io/badge/Material%20Components-757575?style=flat-square&logo=materialdesign&logoColor=white)
![Gradle](https://img.shields.io/badge/Gradle-02303A?style=flat-square&logo=gradle&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-3DA639?style=flat-square&logo=opensourceinitiative&logoColor=white)

</div>

> 학교폭력 상황을 **분기형 시나리오로 직접 겪어 보는** Android 앱입니다.
> 같은 상황도 어떤 선택을 하느냐에 따라 다른 결말로 이어지고, 그 과정에서 자기 대응을 돌아보게 하는 것이 목표입니다.

"학교폭력 예방 교육을 설명으로만 하면 학생들이 남의 일처럼 느낀다"는 생각에서 시작한 개인 프로젝트입니다.

---

## ✨ 주요 기능

| | 기능 | 내용 |
|---|---|---|
| 🎯 | **유형 선택** | 언어폭력 · 금품갈취 · 신체폭력 · 따돌림 네 가지 버튼 (따돌림은 시나리오 작성 전까지 비활성) |
| 🔀 | **분기형 진행** | 상황 제시 → 선택지 2~3개 → 다음 장면 → … → 엔딩 |
| 🎬 | **엔딩** | 선택에 따라 다른 결말 문장이 나오고, 「처음으로 돌아가기」로 다시 시작할 수 있습니다 |
| 🛡️ | **준비되지 않은 분기 안전 처리** | 아직 이어지지 않은 선택지나 비어 있는 유형을 골라도 앱이 종료되지 않고 안내 문구로 끝납니다 |

## 🔀 화면 흐름

```mermaid
%%{init: {"flowchart": {"wrappingWidth": 360}} }%%
flowchart TD
    A["ViolenceTypeActivity<br/>체험할 유형 선택"] -->|"언어폭력 · 금품갈취 · 신체폭력"| B["ScenarioActivity<br/>시나리오 진행 화면"]
    A -.->|"따돌림"| X["선택 버튼 비활성<br/>시나리오 작성 예정"]
    B --> C["ScenarioManager<br/>currentKey = start"]
    C --> D["ScenarioMapProvider<br/>Map&lt;String, Scenario&gt;"]
    D --> E["Scenario<br/>본문 + 선택지 2~3개"]
    E -->|"선택지 탭"| F{"nextId 가 맵에 있나?"}
    F -->|"있음"| C
    F -->|"비어 있음 / 없음"| G["end — 안내 문구로 종료"]
    E -->|"엔딩 장면"| H["결말 문장 표시"]
    H -->|"처음으로 돌아가기"| C
```

## 📊 구현 상태

| 유형 | 장면 수 (엔딩 포함) | 엔딩 수 | 상태 |
|---|---|---|---|
| 언어폭력 | 11 | 3 | 완료 |
| 금품갈취 | 28 | 6 | 완료 |
| 신체폭력 | 15 | 3 | 일부 분기 미연결 (미연결 선택지는 종료로 처리) |
| 따돌림 | 0 | 0 | 시나리오 작성 예정 (선택 버튼 비활성) |

점수·평가 리포트 기능은 아직 없습니다. 지금은 엔딩 문장을 보여 주는 단계까지 구현되어 있습니다.

## 🗂 프로젝트 구조

```
app/src/main/java/com/example/schoolviolencepreventer/
├── model/
│   ├── Scenario.java             한 장면 (본문 + 선택지 목록)
│   ├── Choice.java               선택지 (버튼 문구 + 다음 장면 키)
│   ├── ScenarioManager.java      현재 장면 키 이동 · 종료 · 리셋
│   └── ScenarioMapProvider.java  유형별 시나리오를 Map<키, Scenario> 로 구성
└── ui/
    ├── ViolenceTypeActivity.java 체험할 유형 선택
    └── ScenarioActivity.java     시나리오 진행 화면 (선택지 버튼 최대 3개)
```

- 시나리오는 화면 코드가 아니라 `ScenarioMapProvider`의 데이터(`Map<String, Scenario>`)로 관리합니다.
  장면을 추가하려면 `map.put("키", new Scenario(...))` 한 줄을 더하고, 앞 장면의 `Choice`가 그 키를 가리키게 하면 됩니다.
- `ScenarioManager`가 현재 키를 들고 있다가 선택지의 `nextId`로 이동합니다. `nextId`가 비어 있거나 맵에 없는 키면 종료(`end`)로 처리합니다.

## ▶️ 실행 방법

- Android Studio (Ladybug 이상) · JDK 11
- `compileSdk 34`, `minSdk 24`, `targetSdk 34`

```bash
git clone https://github.com/Chorong0130/SchoolViolencePreventer.git
```

Android Studio에서 폴더를 열고 실행(▶)하면 됩니다. 별도 API 키나 서버는 필요 없습니다.

## 🧱 기술 스택

`Java` · `Android` (AppCompat, Material Components) · `Gradle` (version catalog)

## 🗺 로드맵

- [ ] 따돌림 시나리오 작성 후 버튼 활성화
- [ ] 신체폭력에서 아직 이어지지 않은 분기 13곳 작성
- [ ] 엔딩 후 요약 화면 — 어떤 대응이 도움이 되었는지 한 줄 정리
- [ ] 교사용 수업 활용 가이드 (시나리오별 토론 질문)

## 📄 라이선스

MIT © 2024–2026 윤수인 (Chorong0130)
