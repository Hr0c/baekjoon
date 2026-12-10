import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 세 정수 입력받기
        Scanner scanner = new Scanner(System.in);

        long a = scanner.nextLong();
        long b = scanner.nextLong();
        long c = scanner.nextLong();

        // 세 정수의 합
        long sum = a + b + c;

        // 세 정수의 합 출력
        System.out.println(sum);

        scanner.close();

    }
}
