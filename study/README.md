# Java·Python 2인 스터디

프로그래머스 Lv.0부터 같은 문제를 각자 풀고 서로 설명한다. 공동 스터디 기준 브랜치는 `pair-study`다.

## 참여자

- 서희: [superparkgit](https://github.com/superparkgit)
- 재민: [jeaminlim0000](https://github.com/jeaminlim0000)

## 진행 방식

첫 2주는 주 3회, 회당 40분을 제안하며 실제 일정은 두 사람이 정한다.

모임 전에는 필요한 문법을 공부하고 문제를 풀어 사이트에서 채점한다. 본인 폴더에 코드와 풀이 기록을 올리고 PR을 준비한다. 못 풀었으면 시도한 코드와 막힌 부분을 기록한다.

| 시간 | 내용 |
|---|---|
| 5분 | 준비 상황과 제출 결과 확인 |
| 15분 | 각자 풀이와 사용 문법 설명 |
| 10분 | 오답 원인과 다른 풀이 비교 |
| 10분 | 상호 리뷰와 다음 과제 합의 |

## Java·Python 사용

- 각자 Java 또는 Python으로 풀이한다. 매번 두 언어를 모두 작성할 필요는 없다.
- Java는 `Solution.java`, Python은 `solution.py`로 저장한다.
- 다른 언어로 다시 풀었다면 해당 파일도 추가한다.
- 코드 파일은 직접 풀이한 뒤 추가한다.

## 폴더 구조

```text
study/
├── README.md
├── templates/
│   └── notes.md
├── sessions/
│   └── YYYY-MM-DD.md
└── programmers/lv0/<문제번호>/
    ├── README.md
    ├── superparkgit/
    │   ├── Solution.java 또는 solution.py
    │   └── notes.md
    └── jeaminlim0000/
        ├── Solution.java 또는 solution.py
        └── notes.md
```

- 문제별 `README.md`: 문제 링크와 학습 포인트
- 각자 폴더: 직접 작성한 코드와 오답·질문
- `templates/notes.md`: 풀이 기록 양식
- `sessions/`: 공동 질문·리뷰와 다음 과제

## 브랜치와 리뷰

1. 최신 `pair-study`에서 `study/<아이디>-<문제번호>` 브랜치를 만든다.
2. 본인 폴더에 코드와 `notes.md`를 추가한다.
3. 커밋·푸시 후 **base를 `pair-study`**, compare를 본인 작업 브랜치로 지정해 PR을 연다.
4. 상대가 질문이나 개선 의견을 남긴다.
5. 수정·확인 후 `pair-study`에 병합한다.

서로의 파일과 브랜치는 덮어쓰지 않는다.

```bash
git fetch origin
git switch -c study/superparkgit-120802 origin/pair-study
# 본인 코드와 풀이 기록 작성 후 실행
git add study/programmers/lv0/120802/superparkgit/
git commit -m "feat: 두 수의 합 풀이 추가"
git push -u origin study/superparkgit-120802
```

재민님은 브랜치와 폴더의 `superparkgit`을 `jeaminlim0000`으로 바꾼다.

PR 제목 예시: `[Java] 두 수의 합 풀이 - superparkgit`, `[Python] 두 수의 합 풀이 - jeaminlim0000`.

## 첫 주 과제

| 회차 | 문제 | 핵심 | 상태 |
|---|---|---|---|
| 1 | [두 수의 합](https://school.programmers.co.kr/learn/courses/30/lessons/120802) | 매개변수·덧셈·반환 | 예정 |
| 2 | [두 수의 차](https://school.programmers.co.kr/learn/courses/30/lessons/120803) | 뺄셈·음수 | 예정 |
| 3 | [두 수의 곱](https://school.programmers.co.kr/learn/courses/30/lessons/120804) | 곱셈·자료형 | 예정 |
