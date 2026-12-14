import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 세개의 눈 입력
        Scanner scanner = new Scanner(System.in);
        int firstNumber = scanner.nextInt();
        int secondNumber = scanner.nextInt();
        int thirdNumber = scanner.nextInt();
        scanner.close();

        int[] numbers = {firstNumber, secondNumber, thirdNumber};

        // 상금 계산
        int prize = 0;
        if (firstNumber == secondNumber && secondNumber == thirdNumber) {
            prize = 10000 + firstNumber * 1000;
        } else if (firstNumber == secondNumber || firstNumber == thirdNumber) {
            prize = 1000 + firstNumber * 100;
        } else if (secondNumber == thirdNumber) {
            prize = 1000 + secondNumber * 100;
        } else {
            prize = Math.max(firstNumber, Math.max(secondNumber, thirdNumber)) * 100;
        }

        // 상금 출력
        System.out.println(prize);
    }
}
