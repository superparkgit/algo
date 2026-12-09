# 직접 풀이 기록

- 작성자: jeaminlim0000
- 문제 링크: [나머지 구하기 · 120810](https://school.programmers.co.kr/learn/courses/30/lessons/120810)
- Java 결과: 100점

  ![Java 채점 결과 100점](https://github.com/user-attachments/assets/590ed9b7-ba71-4226-9993-dc27737d2651)

- Python 결과: 100점

  ![Python 채점 결과 100점](https://github.com/user-attachments/assets/30fe3018-3600-42c2-ba0a-7aea5ab899ae)

- 상태: 완료

## 처음 생각한 방법

두 정수를 나눈 나머지를 구하기 위해 `%`를 사용했다. Java와 Python 모두 `num1 % num2`의 결과를 `answer`에 저장한 뒤 반환했다.

## 제출한 풀이

```java
class Solution {
    public int solution(int num1, int num2) {
        int answer = num1 % num2;
        return answer;
    }
}
```

```python
def solution(num1, num2):
    answer = num1 % num2
    return answer
```
