# 직접 풀이 기록

- 작성자: jeaminlim0000
- 문제 링크: [양꼬치 · 120830](https://school.programmers.co.kr/learn/courses/30/lessons/120830)
- Java 결과: 100점

  ![Java 채점 결과 100점](https://github.com/user-attachments/assets/5096db48-59b5-49fc-b662-fb3868ad8e90)

- Python 결과: 100점

  ![Python 채점 결과 100점](https://github.com/user-attachments/assets/50ce512a-42f5-4601-8d47-10124cb40229)

- 상태: 완료

## 처음 생각한 방법

양꼬치 10인분마다 서비스 음료가 1개씩 나온다. 마신 음료 수에서 서비스 음료 수를 빼고, 유료 음료값과 양꼬치값을 더했다. Python에서는 `if`로 10인분 이상인 경우를 따로 계산했고, Java에서는 정수 나눗셈을 이용해 한 식으로 계산했다.

## 막힌 부분과 수정 이유

서비스 음료 개수를 구할 때 Python과 Java에서 `/`, `//`, `%`가 어떻게 다른지 헷갈렸다. 이 문제에서 64인분이면 10인분짜리 묶음이 6개이므로 Python의 `64 // 10`과 Java의 정수 나눗셈 `64 / 10`으로 모두 `6`을 구할 수 있다.

| 연산자 | Python | Java |
| --- | --- | --- |
| `/` | `64 / 10` → `6.4` | `64 / 10` → `6` (`int`끼리). `64.0 / 10` → `6.4` |
| `//` | `64 // 10` → `6` | 한 줄 주석의 시작 |
| `%` | `64 % 10` → 나머지 `4` | `64 % 10` → 나머지 `4` |

Python의 `//`는 나눗셈 결과를 내림한다. 두 입력이 정수면 결과도 정수이고, `64.0 // 10`처럼 실수가 섞이면 `6.0`이 된다. 음수 예시에서는 Python의 `-7 // 2`가 `-4`, Java의 `-7 / 2`가 `-3`이다. `-7 % 2`는 Python에서 `1`, Java에서 `-1`이다.

## 제출한 풀이

```java
class Solution {
    public int solution(int n, int k) {
        int answer = 0;
        answer = n*12000 + (k-n/10)*2000;
        return answer;
    }
}
```

```python
def solution(n, k):
    answer = 0
    if n>=10:
        c= n//10
        a= n*12000
        b= (k-c)*2000
        answer = a+b
    else:
        a= n*12000
        b= k*2000
        answer = a+b
    return answer
```

## 참고 자료·AI 도움을 받은 부분

풀이 후 두 언어의 나눗셈과 나머지 연산자 차이를 AI에 물어봤다.
