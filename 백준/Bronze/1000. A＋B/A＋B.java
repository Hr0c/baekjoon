import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 1. scanner를 이용해 두 정수를 입력받기
        // 2. 두 정수의 합 출력

        // System.in(키보드 입력)을 읽는 Scanner 객체 생성
        Scanner scanner = new Scanner(System.in);

        // nextInt(): 공백이나 줄바꿈 전까지 읽어서 int로 바꿔줌.
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        System.out.println(a + b);

        // 다 쓴 Scanner는 닫아주는 게 좋은 습관
        scanner.close();
    }
}
