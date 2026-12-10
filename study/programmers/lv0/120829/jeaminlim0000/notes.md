# 직접 풀이 기록

- 작성자: jeaminlim0000
- 문제 링크: [각도기 · 120829](https://school.programmers.co.kr/learn/courses/30/lessons/120829)
- Java 결과: 100점

  ![Java 채점 결과 100점](https://github.com/user-attachments/assets/a50a4306-41d9-4fee-a735-c2493bd27a22)

- Python 결과: 100점

  ![Python 채점 결과 100점](https://github.com/user-attachments/assets/c1f4db8a-bef3-4bcb-a93a-65880f0951d3)

- 상태: 완료

## 처음 생각한 방법

각도를 예각, 직각, 둔각, 평각으로 나누고 각 경우를 별도의 `if`로 확인했다. 해당하는 값 `1`, `2`, `3`, `4` 중 하나를 `answer`에 저장해 반환했다.

## 막힌 부분과 수정 이유

- Java에서 둔각의 두 조건을 `and`로 연결해 컴파일 오류가 났다. Java에서는 두 조건을 `&&`로 연결하고, Python에서는 `and`를 쓴다.
- Python에서는 네 개의 `if`와 `return answer`를 함수 안에서 같은 깊이에 맞췄다. 각 조건을 만족할 때 실행하는 대입문은 한 단계 더 들여썼다.
- 평각 조건을 `angle < 180`으로 쓰면 앞에서 넣은 결과를 덮어쓴다. 예를 들어 70도에서 `1`을 저장해도 마지막 조건이 참이라 `4`로 바뀐다. 평각은 정확히 180도이므로 `angle == 180`으로 고쳤다.

## 제출한 풀이

```java
class Solution {
    public int solution(int angle) {
        int answer = 0;
        if (angle<90){
            answer = 1;
        }
        if (angle==90){
            answer = 2;
        }
        if (angle<180 && angle>90){
            answer = 3;
        }
        if (angle==180){
            answer = 4;
        }
        return answer;
    }
}
```

```python
def solution(angle):
    answer = 0
    if angle<90:
        answer = 1
    if angle==90:
        answer = 2
    if angle>90 and angle <180:
        answer = 3
    if angle==180:
        answer = 4
    return answer
```

## 참고 자료·AI 도움을 받은 부분

Java와 Python의 논리 연산자 차이, Python 들여쓰기와 180도 조건을 AI에 물어봤다.
