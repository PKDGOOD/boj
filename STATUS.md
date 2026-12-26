# 문제 상태

| 상태 | 의미 |
|---|---|
| ✅ 해결 | 혼자 힘으로 맞음 (💡/❌였다가 다시 혼자 맞힌 경우 포함) |
| 💡 참고 | 해설이나 힌트를 보고 맞음 → 다시 풀기 |
| ❌ 보류 | 못 풀고 넘어감 → 다시 풀기 |
| 🔁 복습 | ✅/🔁였던 문제를 시간이 지나 다시 혼자 맞음 |

💡/❌ → 혼자 다시 맞히면 ✅, ✅/🔁 → 시간 지나 또 맞히면 🔁, 복습하다 막히면 💡/❌로 되돌립니다.

다시 풀 문제는 이 파일에서 `💡` 또는 `❌`로 검색합니다.

| 문제 | 제목 | 상태 | 날짜 | 메모 |
|---|---|---|---|---|
| [2557](problems/2557) | [Hello World](https://acmicpc.net/problem/2557) | ✅ 해결 | 2026-11-26 |  |
| [1000](problems/1000) | [A+B](https://acmicpc.net/problem/1000) | ✅ 해결 | 2026-11-26 |  |
| [25314](problems/25314) | [코딩은 체육과목 입니다](https://acmicpc.net/problem/25314) | ✅ 해결 | 2026-11-26 |  |
| [10951](problems/10951) | [A+B - 4](https://acmicpc.net/problem/10951) | ✅ 해결 | 2026-11-26 |  |
| [1152](problems/1152) | [단어의 개수](https://acmicpc.net/problem/1152) | 💡 참고 | 2026-11-26 | trim 후 빈 문자열일 때 split 결과가 길이 1이 되는 예외를 놓쳐서 반례 힌트 받음 |
| | | ✅ 해결 | 2026-12-26 |  |
| [10807](problems/10807) | [개수 세기](https://acmicpc.net/problem/10807) | ✅ 해결 | 2026-11-26 |  |
| [1009](problems/1009) | [분산처리](https://acmicpc.net/problem/1009) | ✅ 해결 | 2026-11-26 |  |
| [2562](problems/2562) | [최댓값](https://acmicpc.net/problem/2562) | ✅ 해결 | 2026-11-26 |  |
| [2577](problems/2577) | [숫자의 개수](https://acmicpc.net/problem/2577) | ✅ 해결 | 2026-11-27 | 막힘: 곱이 9자리일 때 div 오버플로우로 런타임 에러(반례 999 999 999) / 개선: %10, /=10 방식이나 문자열로 다시 풀어보기 |
| [2738](problems/2738) | [행렬 덧셈](https://acmicpc.net/problem/2738) | ✅ 해결 | 2026-11-27 |  |
| [2566](problems/2566) | [최댓값](https://acmicpc.net/problem/2566) | ✅ 해결 | 2026-11-28 |  |
| [10818](problems/10818) | [최소, 최대](https://acmicpc.net/problem/10818) | ✅ 해결 | 2026-11-28 |  |
| [25083](problems/25083) | [새싹](https://acmicpc.net/problem/25083) | ✅ 해결 | 2026-11-28 |  |
| [10810](problems/10810) | [공 넣기](https://acmicpc.net/problem/10810) | ✅ 해결 | 2026-11-28 |  |
| [10813](problems/10813) | [공 바꾸기](https://acmicpc.net/problem/10813) | ✅ 해결 | 2026-12-05 |  |
| [5597](problems/5597) | [과제 안 내신 분..?](https://acmicpc.net/problem/5597) | ✅ 해결 | 2026-12-05 |  |
| [1110](problems/1110) | [더하기 사이클](https://acmicpc.net/problem/1110) | ✅ 해결 | 2026-12-06 |  |
| [3052](problems/3052) | [나머지](https://acmicpc.net/problem/3052) | ✅ 해결 | 2026-12-06 |  |
| [27866](problems/27866) | [문자와 문자열](https://acmicpc.net/problem/27866) | ✅ 해결 | 2026-12-07 |  |
| [5338](problems/5338) | [마이크로소프트 로고](https://acmicpc.net/problem/5338) | ✅ 해결 | 2026-12-08 |  |
| [2420](problems/2420) | [사파리월드](https://acmicpc.net/problem/2420) | ✅ 해결 | 2026-12-08 | 막힘: int 뺄셈 오버플로 (힌트: 극단값 테스트) |
| [10872](problems/10872) | [팩토리얼](https://acmicpc.net/problem/10872) | ✅ 해결 | 2026-12-08 | 개선: static 변수 없이 반환값으로 재귀 |
| [4153](problems/4153) | [직각삼각형](https://acmicpc.net/problem/4153) | ✅ 해결 | 2026-12-08 | 개선: 종료 조건 한 곳에서 처리, Math.pow 대신 곱셈 |
| [11723](problems/11723) | [집합](https://acmicpc.net/problem/11723) | ✅ 해결 | 2026-12-08 | 막힘: 한 줄씩 출력해서 시간 초과 (힌트: 입출력 비용) / 아쉬움(성능): Scanner로 입력 받음, 한 줄에 split 3번 함 / 아쉬움(가독성): m+1번 반복함, 참/거짓을 int로 저장함 |
| [2743](problems/2743) | [단어 길이 재기](https://acmicpc.net/problem/2743) | ✅ 해결 | 2026-12-09 |  |
| [2744](problems/2744) | [대소문자 바꾸기](https://acmicpc.net/problem/2744) | ✅ 해결 | 2026-12-09 | 막힘: char에 정수를 더하고 빼면 int가 되어 문자로 안 나옴 (캐스팅 위치) |
| [11654](problems/11654) | [아스키 코드](https://acmicpc.net/problem/11654) | ✅ 해결 | 2026-12-09 |  |
| [10250](problems/10250) | [ACM 호텔](https://acmicpc.net/problem/10250) | ✅ 해결 | 2026-12-09 | 막힘: 나눗셈/나머지로 층과 호수를 구하려다 실패해서 시뮬레이션으로 풀었음 / 아쉬움(성능): 손님마다 반복문으로 한 명씩 배정함 / 아쉬움(가독성): String +=로 자릿수를 맞춤 |
| [25304](problems/25304) | [영수증](https://acmicpc.net/problem/25304) | ✅ 해결 | 2026-12-09 |  |
| [9086](problems/9086) | [문자열](https://acmicpc.net/problem/9086) | ✅ 해결 | 2026-12-12 | 아쉬움(가독성): String 변수에 +=로 두 글자를 이어 붙여 출력함 |
| [2475](problems/2475) | [검증수](https://acmicpc.net/problem/2475) | ✅ 해결 | 2026-12-13 |  |
| [2754](problems/2754) | [학점계산](https://acmicpc.net/problem/2754) | ✅ 해결 | 2026-12-15 |  |
| [15964](problems/15964) | [이상한 기호](https://acmicpc.net/problem/15964) | ✅ 해결 | 2026-12-15 | 막힘: int로 계산해서 큰 입력에서 부분 점수(30점)만 나옴 |
| [31403](problems/31403) | [A + B - C](https://acmicpc.net/problem/31403) | ✅ 해결 | 2026-12-16 |  |
| [30802](problems/30802) | [웰컴 키트](https://acmicpc.net/problem/30802) | ✅ 해결 | 2026-12-16 |  |
| [1181](problems/1181) | [단어 정렬](https://acmicpc.net/problem/1181) | 💡 참고 | 2026-12-18 | 막힘: set을 list로 바꾸면서 정렬하는 방법을 몰라 검색한 코드를 그대로 사용함 |
| | | 💡 참고 | 2026-12-18 | stream 없이 list.sort로 재풀이. 막힘: 비교자 람다에서 int에 compareTo를 호출하고 else를 비워 둬 힌트를 받음 |
| | | ✅ 해결 | 2026-12-24 | 막힘: Set을 List로 바꾸는 방법과 String 사전순 비교 메서드를 외우지 못함 |
| [2675](problems/2675) | [문자열 반복](https://acmicpc.net/problem/2675) | ✅ 해결 | 2026-12-18 |  |
| [10809](problems/10809) | [알파벳 찾기](https://acmicpc.net/problem/10809) | ✅ 해결 | 2026-12-18 |  |
| [10828](problems/10828) | [스택](https://acmicpc.net/problem/10828) | ✅ 해결 | 2026-12-19 |  |
| [1978](problems/1978) | [소수 찾기](https://acmicpc.net/problem/1978) | ✅ 해결 | 2026-12-19 |  |
| [3003](problems/3003) | [킹, 퀸, 룩, 비숍, 나이트, 폰](https://acmicpc.net/problem/3003) | ✅ 해결 | 2026-12-20 |  |
| [1264](problems/1264) | [모음의 개수](https://acmicpc.net/problem/1264) | ✅ 해결 | 2026-12-20 |  |
| [2083](problems/2083) | [럭비 클럽](https://acmicpc.net/problem/2083) | ✅ 해결 | 2026-12-21 |  |
| [9085](problems/9085) | [더하기](https://acmicpc.net/problem/9085) | ✅ 해결 | 2026-12-22 |  |
| [10814](problems/10814) | [나이순 정렬](https://acmicpc.net/problem/10814) | ✅ 해결 | 2026-12-24 | 막힘: 내부 클래스를 static 없이 선언해 main에서 객체를 생성하지 못함 |
| [2751](problems/2751) | [수 정렬하기 2](https://acmicpc.net/problem/2751) | ✅ 해결 | 2026-12-24 | 아쉬움(가독성): 기본 순서 정렬인데도 비교자 람다를 직접 넣음 |
| [2231](problems/2231) | [분해합](https://acmicpc.net/problem/2231) | ✅ 해결 | 2026-12-25 | 막힘: char를 Integer.valueOf로 변환해 숫자 대신 아스키 값이 더해짐 |
| [2292](problems/2292) | [벌집](https://acmicpc.net/problem/2292) | ✅ 해결 | 2026-12-25 | 막힘: 엣지케이스 처리를 놓침 |
| [2798](problems/2798) | [블랙잭](https://acmicpc.net/problem/2798) | ✅ 해결 | 2026-12-25 | 막힘: 첫 합이 M 이하이면 바로 출력하고 종료해서 두 번째 예제에서 틀림 |
| [11650](problems/11650) | [좌표 정렬하기](https://acmicpc.net/problem/11650) | ✅ 해결 | 2026-12-26 |  |
| [11651](problems/11651) | [좌표 정렬하기 2](https://acmicpc.net/problem/11651) | ✅ 해결 | 2026-12-26 |  |
| [2920](problems/2920) | [음계](https://acmicpc.net/problem/2920) | ✅ 해결 | 2026-12-26 | 아쉬움(가독성): 오름차순과 내림차순을 각각 따로 검사함 |
| [8958](problems/8958) | [OX퀴즈](https://acmicpc.net/problem/8958) | ✅ 해결 | 2026-12-26 |  |
