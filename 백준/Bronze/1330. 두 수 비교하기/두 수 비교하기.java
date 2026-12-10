import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 두 정수 입력
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        // A와 B를 비교
        if (a > b) {
            System.out.println(">");
        } else if (a < b) {
            System.out.println("<");
        } else {
            System.out.println("==");
        }

        //System.out.println(a > b ? ">" : a < b ? "<" : "==");
        scanner.close();
    }
}
