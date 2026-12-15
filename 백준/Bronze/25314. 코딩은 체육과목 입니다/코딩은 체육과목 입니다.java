import java.util.Scanner;

public class Main {
    private final static int BYTES_PER_LONG = 4; // long 하나가 담당하는 바이트

    public static void main(String[] args) {
        // 정수 N 입력
        Scanner scanner = new Scanner(System.in);
        int byteCount = scanner.nextInt();

        // 혜아가 생각하는 정수 자료형의 이름 계산 후 출력
        int longCount = byteCount / BYTES_PER_LONG;
        StringBuilder typeName = new StringBuilder();
        for (int i = 0; i < longCount; i++) {
            typeName.append("long ");
        }
        typeName.append("int");

        System.out.println(typeName);
    }
}
