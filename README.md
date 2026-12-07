# Python + Java 알고리즘 공부 기록

Python과 Java 문법 및 백준·프로그래머스 알고리즘을 공부하는 저장소입니다.

## 참고 자료와 직접 학습

`algorithms/`의 최근 자동 생성 자료와 개인 학습 완료는 구분합니다.
오늘부터 Python·Java 참고 풀이를 함께 제공하고, 직접 풀이와 2인 스터디는 [study 운영 안내](study/README.md)에 따라 별도로 기록합니다.
기존 자료와 경로는 유지하며, 과거 Python 누락분은 아직 보완하지 않았습니다.

## 매일 진행 방식

1. 전날 복습 퀴즈
2. 오늘의 문법 설명
3. Python과 Java 비교 예제
4. 예제 문제 연습
5. 프로그래머스 문제 풀이
6. 시험(힌트 없이 진행)
7. 채점 및 오답 기록

## 문법 집중 과정

| 일차 | 학습 주제 | 시험 범위 |
|---|---|---|
| 1일차 | 변수, 자료형, 연산자, 함수 | 계산과 반환 함수 |
| 2일차 | 조건문, 반복문 | 조건 판별과 누적 계산 |
| 3일차 | 배열, 리스트, 문자열 | 순회와 문자열 처리 |
| 4일차 | 정렬, 집합, 맵, 컬렉션 | 빈도 계산과 데이터 가공 |

문법 과정이 끝나면 시간복잡도, 완전탐색, 정렬, 해시, 스택·큐,
DFS·BFS, 그리디, 동적 계획법 순으로 공부한다.

## 채점 원칙

- 매일 시험은 100점 만점이다.
- 정답 여부뿐 아니라 풀이 설명, 문법 정확성, 코드 가독성도 평가한다.
- 실행하지 않거나 검색하지 않고 답한 첫 제출만 최초 점수로 기록한다.
- 틀린 문제는 다음 날 복습하고, 3일 뒤 다시 풀어 숙달 여부를 확인한다.
- Python과 Java를 각각 평가한다.

## 파일 구조

```text
cs-study/
├── README.md
├── progress.md
├── grammar/
│   └── day01.md
└── algorithms/
    ├── README.md
    └── YYYY-MM-DD-problem-name/
        ├── README.md
        ├── solution.py
        └── Solution.java
```

- `progress.md`: 점수와 오답 누적 기록
- `grammar/`: 문법 수업, 연습문제, 시험지
- `algorithms/`: 날짜별 알고리즘 문제와 Python·Java 풀이

## 매일 알고리즘 기록 방법

1. `algorithms/날짜-문제명/` 폴더를 만든다.
2. `README.md`에 문제 링크, 핵심 조건, 풀이 아이디어, 복잡도를 기록한다.
3. `solution.py`와 `Solution.java`에 같은 문제의 풀이를 작성한다.
4. 채점 결과와 실수는 `progress.md`에 기록한다.

## 알고리즘 풀이 현황

| 날짜 | 문제 | 난이도 | Python | Java |
|---|---|---|---|---|
| 2026-09-18 | [피자 나눠 먹기 (1)](algorithms/2026-09-18-pizza/README.md) | Lv. 0 | 완료 | 완료 |
| 2026-09-23 | [짝수는 싫어요](algorithms/2026-09-23-odd-numbers/README.md) | Lv. 0 | 완료 | 완료 |
| 2026-09-23 | [상수](algorithms/2026-09-23-boj-2908/README.md) | Bronze II | - | 로컬 테스트 완료 |
| 2026-09-24 | [짝수와 홀수](algorithms/2026-09-24-even-or-odd/README.md) | Lv. 1 | 완료 | 완료 |
| 2026-09-25 | [숫자의 합](algorithms/2026-09-25-boj-11720/README.md) | Bronze IV | - | 로컬 테스트 완료 |
| 2026-09-26 | [최소, 최대](algorithms/2026-09-26-boj-10818/README.md) | Bronze III | - | 로컬 테스트 완료 |
| 2026-09-28 | [최댓값](algorithms/2026-09-28-boj-2562/README.md) | Bronze III | - | 로컬 테스트 완료 |
| 2026-09-29 | [X보다 작은 수](algorithms/2026-09-29-boj-10871/README.md) | Bronze V | - | 로컬 테스트 완료 |
| 2026-09-30 | [나머지](algorithms/2026-09-30-boj-3052/README.md) | Bronze II | - | 로컬 테스트 완료 |
| 2026-10-01 | [과제 안 내신 분..?](algorithms/2026-10-01-boj-5597/README.md) | Bronze III | - | 로컬 테스트 완료 |
| 2026-10-02 | [공 넣기](algorithms/2026-10-02-boj-10810/README.md) | Bronze III | - | 로컬 테스트 완료 |
| 2026-10-04 | [공 바꾸기](algorithms/2026-10-04-boj-10813/README.md) | Bronze II | - | 로컬 테스트 완료 |
| 2026-10-05 | [바구니 뒤집기](algorithms/2026-10-05-boj-10811/README.md) | Bronze II | - | 로컬 테스트 완료 |
| 2026-10-06 | [평균](algorithms/2026-10-06-boj-1546/README.md) | Bronze I | - | 로컬 테스트 완료 |
| 2026-10-07 | [문자열 반복](algorithms/2026-10-07-boj-2675/README.md) | Bronze II | - | 로컬 테스트 완료 |
| 2026-10-08 | [알파벳 찾기](algorithms/2026-10-08-boj-10809/README.md) | 기초 문자열 | - | 로컬 테스트 완료 |
| 2026-10-10 | [팰린드롬인지 확인하기](algorithms/2026-10-10-boj-10988/README.md) | 기초 두 포인터 | - | 로컬 테스트 완료 |
| 2026-10-11 | [단어의 개수](algorithms/2026-10-11-boj-1152/README.md) | 기초 문자열 | - | 로컬 테스트 완료 |
| 2026-10-12 | [숫자의 개수](algorithms/2026-10-12-boj-2577/README.md) | 기초 빈도 배열 | - | 로컬 테스트 완료 |
| 2026-10-13 | [개수 세기](algorithms/2026-10-13-boj-10807/README.md) | 기초 조건 누적 | - | 로컬 테스트 완료 |
| 2026-10-14 | [OX퀴즈](algorithms/2026-10-14-boj-8958/README.md) | 기초 상태 누적 | - | 로컬 테스트 완료 |
| 2026-10-15 | [단어 길이 재기](algorithms/2026-10-15-boj-2743/README.md) | 기초 문자열 | - | 로컬 테스트 완료 |
| 2026-10-17 | [문자열](algorithms/2026-10-17-boj-9086/README.md) | 기초 인덱스 | - | 로컬 테스트 완료 |
| 2026-10-18 | [아스키 코드](algorithms/2026-10-18-boj-11654/README.md) | 기초 형 변환 | - | 로컬 테스트 완료 |
| 2026-10-19 | [수 정렬하기](algorithms/2026-10-19-boj-2750/README.md) | 기초 정렬 | - | 로컬 테스트 완료 |
| 2026-10-20 | [대표값2](algorithms/2026-10-20-boj-2587/README.md) | 기초 정렬·집계 | - | 로컬 테스트 완료 |
| 2026-10-21 | [커트라인](algorithms/2026-10-21-boj-25305/README.md) | 기초 정렬·순위 | - | 로컬 테스트 완료 |
| 2026-10-22 | [소트인사이드](algorithms/2026-10-22-boj-1427/README.md) | 기초 문자 정렬 | - | 로컬 테스트 완료 |
| 2026-10-23 | [숫자 카드](algorithms/2026-10-23-boj-10815/README.md) | 이진 탐색 입문 | - | 로컬 테스트 완료 |
| 2026-10-24 | [수 찾기](algorithms/2026-10-24-boj-1920/README.md) | 이진 탐색 복습 | - | 로컬 테스트 완료 |
| 2026-10-25 | [숫자 카드 2](algorithms/2026-10-25-boj-10816/README.md) | HashMap 빈도 | - | 로컬 테스트 완료 |
| 2026-10-26 | [문자열 집합](algorithms/2026-10-26-boj-14425/README.md) | HashSet 조회 | - | 로컬 테스트 완료 |
| 2026-10-27 | [듣보잡](algorithms/2026-10-27-boj-1764/README.md) | 집합·결과 정렬 | - | 로컬 테스트 완료 |
| 2026-10-31 | [대칭 차집합](algorithms/2026-10-31-boj-1269/README.md) | 집합 개수 복습 | - | 로컬 테스트 완료 |
