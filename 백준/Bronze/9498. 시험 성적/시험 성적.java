import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // 시험 점수 입력받기
        Scanner scanner = new Scanner(System.in);
        int score = scanner.nextInt();

        scanner.close();

        // 조건에 따른 성적 출력하기
        if (score >= 90) {
            System.out.println("A");
        } else if (score >= 80) {
            System.out.println("B");
        } else if (score >= 70) {
            System.out.println("C");
        } else if (score >= 60) {
            System.out.println("D");
        } else {
            System.out.println("F");
        }

    }
}
