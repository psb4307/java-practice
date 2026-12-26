import java.util.Random;
import java.util.Scanner;

public class C_scanner {
    public void Calculator() {
        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번째 정수 : ");
        int a = sc.nextInt();
        System.out.print("두 번째 정수 : ");
        int b = sc.nextInt();
        sc.nextLine(); // 남아있는 버퍼 없애주기
        System.out.print("연산 기호 입력 : ");
        char c = sc.nextLine().charAt(0);
        if (c != '+' && c!= '-' && c!= '*' && c!= '/') {
            System.out.println("입력하신 연산은 없습니다. 프로그램을 종료합니다. ");
            return;
        }
        if (c == '+') {
            System.out.printf("%d + %d = %d", a, b, (a+b));
        }else if (c == '-') {
            System.out.printf("%d - %d = %d", a, b, (a-b));
        }else if (c == '*') {
            System.out.printf("%d * %d = %d", a, b, (a * b));
        }else if (c == '/') {
            System.out.printf("%d / %d = %d", a, b, (a / b));
        }

    }
    public void Fruit() {
        Scanner sc = new Scanner(System.in);
        System.out.print("과일 이름을 입력하세요 : ");
        String a = sc.nextLine();
        if (!a.equals("사과") && !a.equals("바나나") && !a.equals("복숭아") && !a.equals("키위")) {
            System.out.println("준비된 상품이 없습니다.");
            return;
        }else if ( a.equals("사과")) {
            System.out.println("사과의 가격은 1000원입니다!");
        }else if ( a.equals("바나나")) {
            System.out.println("바나나의 가격은 3000원입니다! ");
        }else if (a.equals("복숭아")) {
            System.out.println("복숭아의 가격은 20000원입니다! ");
        }else if (a.equals("키위")) {
            System.out.println("키위의 가격은 2원입니다! ");
        }

    }
    public void Random() {
        Random random = new Random();
        int quiz = random.nextInt(100)+1;
        Scanner sc = new Scanner(System.in);
        System.out.print("1과 100 사이의 정수 입력 :");
        int count = 0;

        while(true) {
            System.out.println("정수를 입력하세요 : ");
            int user = sc.nextInt();
            count++;

            if (user>quiz) {
                System.out.println("입력하신 정수보다 작습니다");
            }else if (user<quiz) {
                System.out.println("입력하신 정수보다 큽니다");
            }else {
                System.out.printf("정답입니다. %d회만에 정답을 맞췄습니다!", count);
                break;
            }
        }



    } // 이건 좀 어렵다. 답안 참고 요망
    public void StrIndex() {
        Scanner sc = new Scanner(System.in);
        System.out.print("문자열을 입력해주세요: ");
        String munjayeol = sc.nextLine();


        for (int i = 0; i<munjayeol.length(); i++) {
            char ch = munjayeol.charAt(i);

            if (!((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z'))) { // 괄호 개수 잘 세라 쫌
                System.out.println("영문자가 아닌 문자가 포함되어 있습니다");
                 return;
            }

        }
        System.out.print("문자 입력 : ");
        char index = sc.nextLine().charAt(0); // 이거 위치 조절 잘할 것
        int count = 0;
        for (int i = 0; i<munjayeol.length(); i++) {
            if (munjayeol.charAt(i) == index) {
                count++;
            }
        }
        System.out.printf("포함된 개수 : %d개 ", count);
    }
}

