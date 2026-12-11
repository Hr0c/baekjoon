import java.util.Scanner;

public class Main {
    static final int DAY_HOUR = 24;
    static final int MINUTE_PER_HOUR = 60;

    public static void main(String[] args) {
        // 현재 시각, 요리 시간 입력
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        // 요리 시간 계산
        // 55 + 45 100 / 60 = 1, 100 % 60 = 40
        int endTotalMinutes = b + c;
        int ensMinutes = endTotalMinutes % MINUTE_PER_HOUR;
        int endHour = a + (endTotalMinutes / MINUTE_PER_HOUR);

        if (endHour >= DAY_HOUR) {
            endHour -= DAY_HOUR;
        }

        // 종료 시각 출력
        System.out.println(endHour + " " + ensMinutes);
    }
}
