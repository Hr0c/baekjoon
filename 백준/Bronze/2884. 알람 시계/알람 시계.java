import java.util.Scanner;

public class Main {
    static final int ALARM_EARLY_MINUTES = 45;
    static final int FIRST_HOUR = 0;
    static final int LAST_HOUR = 23;

    public static void main(String[] args) {
        // 두 정수 입력
        Scanner scanner = new Scanner(System.in);
        int h = scanner.nextInt();
        int m = scanner.nextInt();
        scanner.close();

        // 시간 계산
        if (m >= ALARM_EARLY_MINUTES) {
            m -= ALARM_EARLY_MINUTES;
        } else if (h == FIRST_HOUR) {
            h = LAST_HOUR;
            m += 15;
        } else {
            h -= 1;
            m += 15;
        }

        // 알람 시간 출력
        System.out.println(h + " " + m);
    }
}
