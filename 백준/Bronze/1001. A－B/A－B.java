import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 설계
        // 1. Scanner를 이용해 두 정수를 입력 받는다.
        // 2. 두 정수의 차를 출력한다.

        // Scanner 객체 생성, System in(키보드 입력)을 읽는다.
        Scanner scanner = new Scanner(System.in);

        // nextInt() 줄바꿈이나 공백전까지 읽어서 int로 바꿔줌.
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        System.out.println(a-b);

        scanner.close();
    }
}
