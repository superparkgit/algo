# 직접 풀이 기록

- 작성자: jeaminlim0000
- 문제 링크: [두 수의 합 구하기](https://school.programmers.co.kr/learn/courses/30/lessons/120802)
- Java 결과: 샘플 테스트 2/2 통과

  ![Java 샘플 테스트 결과](https://raw.githubusercontent.com/superparkgit/algo/2ad50d30da5e0a0e21a3b55c05443ed45a597bc8/study/programmers/lv0/120802/jeaminlim0000/java-result.png)

- Python 결과: 샘플 테스트 2/2 통과

  ![Python 샘플 테스트 결과](https://raw.githubusercontent.com/superparkgit/algo/2ad50d30da5e0a0e21a3b55c05443ed45a597bc8/study/programmers/lv0/120802/jeaminlim0000/python-result.png)

- 상태: 완료

## 처음 생각한 방법

입력값이 `int`인 정수라서 `1 + 1`을 계산하면 `2`가 나온다고 생각했다. 그래서 `num1`과 `num2`를 더해 `answer`에 저장하고 반환했다.

## 막힌 부분과 수정 이유

같은 `1`이라도 정수와 문자열에서 `+`의 동작이 달라 헷갈렸다. 정수 `1 + 1`은 `2`이고, Java와 Python에서 문자열 `"1" + "1"`은 `"11"`이 된다.

Java에서 큰따옴표로 쓴 `"1"`은 `String`이고, 작은따옴표로 쓴 `'1'`은 `char`다. `char digit = '1';`에서 작은따옴표가 문자 리터럴을 만들고, `char`는 그 값을 담는 변수의 타입이다. `"1" + "1"`은 문자열 `"11"`이 되고, `'1' + '1'`은 문자 코드 `49 + 49`를 더해 정수 `98`이 된다. 숫자 `1`이 필요하면 `digit - '0'`으로 변환할 수 있다. Python에서는 작은따옴표와 큰따옴표가 모두 문자열을 나타낸다.

## 직접 실행한 입력·예상 결과·실제 결과

| 입력 | 예상 결과 | 실제 결과 |
| --- | --- | --- |
| 2, 3 | 5 | Java·Python 통과 |
| 100, 2 | 102 | Java·Python 통과 |

## 참고 자료·AI 도움을 받은 부분

풀이 후 Java, Python, C에서 자료형에 따라 `+`가 어떻게 동작하는지 AI 설명으로 확인했다.

## 상대에게 물어볼 질문

## 다음 복습
