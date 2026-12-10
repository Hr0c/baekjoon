import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // 두 정수 입력 받기(두 줄로)
        Scanner scanner = new Scanner(System.in);
        int firstInt = scanner.nextInt();
        int secondInt = scanner.nextInt();

        // 첫 정수와 일의 자리 수의 곱셈의 결과
        int oneDigit = secondInt % 10;
        System.out.println(firstInt * oneDigit);

        // 첫 정수와 일의 자리 수의 곱셈의 결과
        int tensDigit = (secondInt % 100) / 10;
        System.out.println(firstInt * tensDigit);

        // 첫 정수와 일의 자리 수의 곱셈의 결과
        int hundredsDigit = secondInt / 100;
        System.out.println(firstInt * hundredsDigit);

        // 총 결과
        int totalResult = firstInt * secondInt;
        System.out.println(totalResult);
        
        scanner.close();
    }
}
