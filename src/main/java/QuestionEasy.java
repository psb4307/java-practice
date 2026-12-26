public class QuestionEasy
{

    public static void main(String[] args) {

        /* Q1. 정수를 하나 입력 받아 그 수가 양수이면 "양수다." 라고 출력하고,
         * 양수가 아닌 경우 "양수가 아니다." 라고 출력하세요.
         *
         * -- 입력 예시 --
         * 정수를 하나 입력하세요 : 5
         *
         * -- 출력 예시 --
         * 양수다.
         * */
        A_scanner a_scanner = new A_scanner();
        //a_scanner.testSimplePlus();

        /* Q2. 정수를 입력 받아 그 수가 짝수인지 홀수인지 판단해서 결과를 출력하세요.
         * 짝수인 경우 "짝수다." 출력, 홀수인 경우 "홀수다." 출력
         *
         * -- 입력 예시 --
         * 정수를 하나 입력하세요 : 5
         *
         * -- 출력 예시 --
         * 홀수다.
         * */
        A_scanner a_scanner1 = new A_scanner();
        //a_scanner1.testSimpleEven();

        /* Q3. 1부터 10까지 합계를 구하고 결과를 출력하세요. (반복문 사용)
         *
         * -- 출력 예시 --
         * 1부터 10까지의 합 : 55
         * */
        A_scanner a_scanner2 = new A_scanner();
        //a_scanner2.testSimpleSum();

        /* Q4. 정수 한 개를 입력 받고, 1부터 입력 받은 정수까지의 합을 계산해서 출력하세요.
         *
         * -- 입력 예시 --
         * 정수를 입력하세요 : 5
         *
         * -- 출력 예시 --
         * 1부터 5까지의 합 : 15
         * */
        A_scanner a_scanner3 = new A_scanner();
        //a_scanner3.testSimplePlus1();

        /* Q5. 1부터 입력받은 정수까지의 짝수의 합을 구하세요.
         *
         * -- 입력 예시 --
         * 정수를 입력하세요 : 10
         *
         * -- 출력 예시 --
         * 1부터 10까지 짝수의 합 : 30
         * */
        A_scanner a_scanner4 = new A_scanner();
        a_scanner4.testSimplePlusEven();
    }

}
