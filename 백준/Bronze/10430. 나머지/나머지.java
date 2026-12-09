import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 정수 a, b, c 입력
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        // 변수 생성, 계산
        int sumMod = (a + b) % c;
        int modSum = ((a % c) + (b % c)) % c;
        int productMod = (a * b) % c;
        int modProduct = ((a % c) * (b % c)) % c;

        // 출력
        System.out.println(sumMod);
        System.out.println(modSum);
        System.out.println(productMod);
        System.out.println(modProduct);
        scanner.close();
    }
}
