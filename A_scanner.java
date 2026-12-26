import java.util.Scanner;

public class A_scanner {
    public void testSimplePlus() {
        Scanner sc = new Scanner(System.in);
        {
            System.out.println("정수 하나 입력하세요 : ");
            int a = sc.nextInt();
            if (a >= 0) {
                System.out.println("양수입니다 : ");
            } else {
                System.out.println("음수입니다 : ");
            }
        }
    }

    public void testSimpleEven() {
        Scanner sc = new Scanner(System.in);
            System.out.println("정수 하나 입력하세요 : ");
            int a = sc.nextInt();
            if (a % 2 == 0) {
                System.out.println("짝수입니다 ");
            } else {
                System.out.println("홀수입니다 ");

        }
    }
    public void testSimpleSum() {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        int a = 0;
        while (a<=10){
            sum+=a;
            a++;
        }
        System.out.println("1부터 10까지의 합 : " + sum);
    }
    public void testSimplePlus1() {
        Scanner sc = new Scanner(System.in);
        System.out.print("1보다 큰 정수 하나 입력 : ");
        int a = sc.nextInt();
        int b = 1;
        int sum = 0;
        while (b <= a){
            sum+=b;
            b++;
        }
        System.out.println("1부터 입력하신 숫자까지의 합: "+sum);
    }
    public void testSimplePlusEven() {
        Scanner sc = new Scanner(System.in);
        System.out.print("1보다 큰 정수 입력 : ");
        int a = sc.nextInt();
        int sum = 0;
        int b = 2;
        while ( b <= a){
            sum += b;
            b+=2;
        }
        System.out.println("1부터 입력한 정수까지의 짝수의 합 : " +sum);
    }

}