# java-study

[Outing](https://github.com/puzzle-in-the-park/Outing) 로드맵 **1단계 · Java 기초 다지기** 공부 저장소입니다.
PHP 개발자가 Java를 익히면서 콘솔용 **여행 경비 계산기**를 만들어 갑니다.

- 공부 기록(TIL): https://devpuzzle.tistory.com/

## 빠른 시작

필요한 것: Git, Docker Desktop, VS Code(+ Dev Containers 확장)

1. VS Code에서 `F1` → **Dev Containers: Clone Repository in Container Volume...** → 이 저장소 주소 입력
2. 컨테이너 터미널에서 `java -version`으로 25 버전인지 확인
3. 실행해 보기: `java week1/Hello.java`

## 계획 (4주, 주 10시간)

| 주차 | 주제 | 여행 경비 계산기 |
|---|---|---|
| 1주차 | Java 실행 구조, 정적 타입, 연산, String, 제어문, 메서드 (PHP와 비교) | v0: 총액과 1인당 금액 |
| 2주차 | 클래스와 캡슐화, 접근 제어자, record·enum, 인터페이스와 다형성, 상속과 조합 + Gradle·JUnit 시작 | v1: 여행·참가자·지출 모델 |
| 3주차 | 컬렉션과 제네릭, 람다와 스트림, 예외 처리, switch 패턴 매칭, BigDecimal·java.time | v2: 정산 (누가 누구에게 얼마) |
| 4주차 | 테스트 보강, GitHub Actions CI, 리팩터링, 회고 | v1.0 완성 |

## 진행 기록

### 1주차
- [ ] 1-1 Java는 어떻게 실행될까 — `week1/Hello.java`, `week1/HelloClassic.java`
- [ ] 1-2 타입: 기본형과 참조형, `var`, 정수 나눗셈과 오버플로, 돈 계산
- [ ] 1-3 String과 비교, 텍스트 블록, 제어문(switch 식), 배열과 메서드
- [ ] 1-4 실습: 여행 경비 계산기 v0
