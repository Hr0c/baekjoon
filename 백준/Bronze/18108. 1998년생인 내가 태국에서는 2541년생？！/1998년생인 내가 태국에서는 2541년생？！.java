import java.util.Scanner;

public class Main {
    //서기연도 = 불기연도 - 543
    static final int BUDDHIST_ERA_OFFSET = 543;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // 변수 생성
        int buddhistYear = scanner.nextInt();
        int christianYear = buddhistYear - BUDDHIST_ERA_OFFSET;

        // 서기 연도 출력
        System.out.println(christianYear);
        scanner.close();
    }
}

