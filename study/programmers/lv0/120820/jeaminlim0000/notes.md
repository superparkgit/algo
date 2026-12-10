# 직접 풀이 기록

- 작성자: jeaminlim0000
- 문제 링크: [나이 출력 · 120820](https://school.programmers.co.kr/learn/courses/30/lessons/120820)
- Java 결과: 100점

  ![Java 채점 결과 100점](https://github.com/user-attachments/assets/8c0e9c53-0904-43bb-99bd-b66c97e9a891)

- Python 결과: 100점

  ![Python 채점 결과 100점](https://github.com/user-attachments/assets/4ca78842-e0a6-4e53-86f7-33d9f9a620b5)

- 상태: 완료

## 처음 생각한 방법

2022년 기준이고 태어난 해에 1살이므로, `2022 - (age - 1)`을 계산하면 출생 연도가 나온다. Java와 Python 모두 같은 식인 `2023 - age`의 결과를 `answer`에 저장해 반환했다.

## 막힌 부분과 수정 이유

Java에서 `int answer = 0;`으로 이미 변수를 선언했다. 다음 줄에 `int answer = 2023 - age;`를 쓰면 같은 범위에서 `answer`를 다시 선언하므로 컴파일 오류가 난다. 그래서 `answer = 2023 - age;`로 기존 변수에 계산 결과를 대입했다.

## 제출한 풀이

```java
class Solution {
    public int solution(int age) {
        int answer = 0;
        answer = 2023 - age;
        return answer;
    }
}
```

```python
def solution(age):
    answer = 0
    answer = 2023-age
    return answer
```

## 참고 자료·AI 도움을 받은 부분

Java에서 변수 선언과 기존 변수에 값을 대입하는 방법의 차이를 AI에 물어봤다.
