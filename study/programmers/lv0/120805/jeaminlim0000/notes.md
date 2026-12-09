# 직접 풀이 기록

- 작성자: jeaminlim0000
- 문제 링크: [몫 구하기 · 120805](https://school.programmers.co.kr/learn/courses/30/lessons/120805)
- Java 결과: 100점

  ![Java 채점 결과 100점](https://github.com/user-attachments/assets/a9eabc72-6b4e-434e-937d-87e4079ea289)

- Python 결과: 100점

  ![Python 채점 결과 100점](https://github.com/user-attachments/assets/755de67a-ccea-463f-9427-e1e58a277e94)

- 상태: 완료

## 처음 생각한 방법

두 수를 나눈 뒤 정수 몫을 반환했다. Java에서는 `int`끼리 `/`로 나눠 결과를 `answer`에 저장했다. Python에서는 `/`로 나눈 값을 `answer`에 저장하고 `int(answer)`로 정수로 바꿔 반환했다.

## 막힌 부분과 수정 이유

Python에서 `int(answer) = num1 / num2`처럼 쓸 수 있는지 헷갈렸다. `int(answer)`는 변환 결과를 만드는 함수 호출이다. `=`의 왼쪽에는 값을 담을 변수인 `answer`를 쓰고, 계산과 변환은 오른쪽에서 `answer = int(num1 / num2)`처럼 할 수 있다. 제출한 풀이는 `return int(answer)`에서 변환했다.

또 `//`는 나눗셈 결과를 내림하므로, 두 입력이 양의 정수인 이 문제에서는 `return num1 // num2`로 정수 몫을 바로 구할 수 있다. 예를 들어 `7 / 2`는 `3.5`이고, `7 // 2`는 `3`이다.

## 제출한 풀이

```java
class Solution {
    public int solution(int num1, int num2) {
        int answer = num1/num2;
        return answer;
    }
}
```

```python
def solution(num1, num2):
    answer = num1/num2
    return int(answer)
```

## 참고 자료·AI 도움을 받은 부분

풀이 후 `int()`를 쓸 수 있는 위치와 `//`의 동작을 AI에 물어봤다.
