import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 테스트 케이스의 개수 T 입력받기
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();

        StringBuilder result = new StringBuilder();

        // 반복문을 이용해 각 테이스트 케이스 마다 A+B 출력
        for (int i = 0; i < t; i++) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
//            result.append(a + b + "\n");
            result.append(a + b).append('\n');
        }
        scanner.close();

        System.out.print(result);
    }
}
