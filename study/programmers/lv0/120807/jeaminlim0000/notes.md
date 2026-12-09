# 직접 풀이 기록

- 작성자: jeaminlim0000
- 문제 링크: [숫자 비교하기 · 120807](https://school.programmers.co.kr/learn/courses/30/lessons/120807)
- Java 결과: 100점

  ![Java 채점 결과 100점](https://github.com/user-attachments/assets/7993d5e0-633e-46ad-9817-2207c8de1019)

- Python 결과: 100점

  ![Python 채점 결과 100점](https://github.com/user-attachments/assets/e56255ba-d6da-4e27-835b-a9c0487d7b63)

- 상태: 완료

## 처음 생각한 방법

`num1 == num2`로 두 정수를 비교했다. 같으면 `answer`에 `1`을, 다르면 `-1`을 저장하고 마지막에 반환했다.

## 막힌 부분과 수정 이유

Python 풀이를 Java로 옮길 때 Java에도 `if`와 `else`가 있는지 헷갈렸다. Java에서는 조건을 소괄호 `()`에 쓰고, 각 분기에서 실행할 코드를 중괄호 `{}`로 감싼다. 두 정수의 값은 두 언어에서 모두 `==`로 비교했다.

## 제출한 풀이

```java
class Solution {
    public int solution(int num1, int num2) {
        int answer = 0;
        if(num1 == num2){
            answer = 1;
        }else{
            answer = -1;
        }

        return answer;
    }
}
```

```python
def solution(num1, num2):
    answer = 0
    if num1 == num2:
        answer = 1
    else:
        answer = -1
    return answer
```

## 참고 자료·AI 도움을 받은 부분

Java의 `if`·`else` 문법과 괄호 사용법을 AI에 물어봤다.
