import java.util.Scanner;

public class B_scanner {
    public void IfEven() {
        Scanner sc = new Scanner(System.in);
        System.out.print("1 ~ 10 사이 정수 입력 : ");
        int a = sc.nextInt();
        if (a<1 || a>10){
            System.out.println("반드시 1 ~ 10 사이의 정수를 입력해야 합니다");
            return;
        }
        if (a %2 == 0) {
            System.out.println("짝수입니다");
        }else {
            System.out.println("홀수입니다");
        }
    }
    public void BMICalculator() {
        Scanner sc = new Scanner(System.in);
        System.out.print("체중을 입력해주세요 ");
        double kg = sc.nextDouble();
        System.out.print("키를 입력해주세요 ");
        double height = sc.nextDouble()/100.0;
        double Bmi = (kg/(height*height));
        if (Bmi <20){
            System.out.println("당신은 저체중입니다");
        }else if (Bmi <25){
            System.out.println("당신은 정상체중입니다");
        }else if (Bmi <30){
            System.out.println("당신은 과체중입니다");
        }else{
            System.out.println("당신은 비만입니다");
        }
    }
    public void Index() {
        Scanner sc = new Scanner(System.in);
        System.out.print("문자열을 낋여오세오 : ");
        String a = sc.nextLine();
        for(int i = 0; i < a.length(); i++) {
            System.out.println(i + " : " + a.charAt(i));
        }
    }
}
