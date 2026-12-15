import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // n 입력받기
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();

        // 반복문을 이용해 1부터 n까지 합을 출력
        int result = sum(n);
        System.out.println(result);
    }

    static int sum (int n) {
        int result = 0;
        for(int i = 1; i <= n; i++) {
            result += i;
        }
        return result;
    }
}
