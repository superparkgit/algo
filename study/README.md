# 파일 업로드와 PR 안내

공동본은 **pair-study**, 작업 공간은 **study/seohee·study/jaemin**입니다. main에는 풀이를 올리지 않습니다. [과제·현황 보기](../README.md)

## 1. 작업 전 최신 공동본 받기

컴퓨터에서 Git으로 작업한다면 다음 순서입니다. `algo` 저장소 폴더에서 실행합니다.

서희:

```bash
git status
git fetch origin
git switch study/seohee
git merge origin/pair-study
git push origin study/seohee
```

재민:

```bash
git status
git fetch origin
git switch study/jaemin
git merge origin/pair-study
git push origin study/jaemin
```

저장하지 않은 작업이 있으면 먼저 보존합니다. 병합 충돌이 발생하면 작업을 멈추고 확인하며, 강제 푸시나 파일 덮어쓰기로 없애지 않습니다. 웹에서만 작업할 때도 최신 내용이 반영되지 않았다면 동기화를 요청한 뒤 파일을 올립니다.

## 2. GitHub에서 파일 올리기

1. 저장소 Code 화면의 브랜치 선택 메뉴에서 **본인 작업 브랜치**를 고릅니다.
2. 아래 경로로 들어갑니다.

```text
study/programmers/lv0/<문제번호>/
├── superparkgit/        서희가 올릴 폴더
└── jeaminlim0000/       재민이 올릴 폴더
```

재민님의 브랜치명은 study/jaemin이지만 폴더명은 **jeaminlim0000**입니다. 문제 번호를 확인하고 상대 폴더는 수정하지 않습니다.

3. **Add file → Upload files**에서 실제 작성한 코드·사진을 올립니다.
4. 사진 이름은 java-result.png와 python-result.png를 권장합니다. 이미 같은 결과를 올렸다면 중복 첨부하지 않습니다.
5. notes.md는 연필 버튼으로 수정합니다. 사진을 표시할 위치에 다음을 적습니다.

```markdown
### Java
![Java 결과](java-result.png)

### Python
![Python 결과](python-result.png)
```

6. 커밋 메시지를 적고 **Commit directly to 본인 작업 브랜치**를 선택합니다. 새 브랜치 생성은 선택하지 않습니다.

커밋 예시: `docs: 몫 구하기 채점 사진과 학습 기록 추가`.

## 3. PR 열기

- 서희: **base pair-study ← compare study/seohee**
- 재민: **base pair-study ← compare study/jaemin**

같은 브랜치의 열린 PR이 있으면 그대로 사용합니다. 추가 파일과 수정 커밋은 같은 PR에 자동으로 포함됩니다. 기존 PR이 이미 병합됐다면 본인 브랜치에서 새 PR만 열고, 브랜치를 새로 만들지는 않습니다.

PR 제목 예시: `[풀이] 몫 구하기 Java·Python - 재민`.

본문은 문제 링크, 언어별 채점 결과, 헷갈린 문법, 상대에게 물어볼 질문을 적습니다. **Files changed**에서 본인 문제·폴더인지 확인합니다.

## 4. 리뷰·병합 후 다음 문제

상대가 확인하고 질문을 남깁니다. 필요한 수정을 같은 작업 브랜치에 올리고 pair-study에 병합합니다. **Delete branch는 누르지 않습니다.** 다음 작업 전에 1번으로 돌아가 최신 공동본을 받습니다.

사진만 올린 경우 코드 파일 업로드까지 완료된 것으로 표시하지 않습니다. 샘플 통과와 최종 채점 점수도 구분합니다. 진행 현황은 실제 notes.md와 채점 증거에 맞춰 갱신합니다.
