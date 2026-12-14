import java.util.Scanner;

public class Main {
    private static final int MAX_MULTIPLIER = 9;

    public static void main(String[] args) {
        // 정수 n 입력받기
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        scanner.close();

        // 반복문을 통해 구구단 n단 출력하기
        for (int i = 1; i <= MAX_MULTIPLIER; i++) {
            System.out.println(n + " * " + i + " = " + n * i);
        }
    }
}
