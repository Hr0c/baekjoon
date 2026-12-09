import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // 가입하려는 아이디를 입력 받는다.
        Scanner scanner = new Scanner(System.in);
        String id = scanner.nextLine();
        // 같은 경우 ??!를 붙여서 출력
        System.out.println(id + "??!");
        scanner.close();
    }
}
