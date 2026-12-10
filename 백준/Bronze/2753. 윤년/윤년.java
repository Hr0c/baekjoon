import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 연도 입력 받기
        Scanner scanner = new Scanner(System.in);
        int year = scanner.nextInt();
        scanner.close();

        // 윤년 공식
        boolean isLeapYear = year % 4 == 0 && year % 100 != 0 || year % 400 == 0;

        // 조건문을 이용해 윤년 여부 판별
        if (isLeapYear) {
            System.out.println(1);
        } else {
            System.out.println(0);
        }

        // System.out.println(isLeapYear ? 1 : 0);
    }
}
