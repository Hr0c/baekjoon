import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        // 첫째 줄 입력 n
        int n = Integer.parseInt(reader.readLine());

        // 둘째줄 입력
        StringTokenizer tokenizer = new StringTokenizer(reader.readLine());

        // 배열을 통해 정수화
        int[] numbers = new int[n];
        for (int i = 0; i < n; i++) {
            numbers[i] = Integer.parseInt(tokenizer.nextToken());
        }

        // 셋째줄 입력
        int targetNumber = Integer.parseInt(reader.readLine());
        reader.close();

        // targetNumber와 같은 수의 개수 세기
        int count = 0;
        for (int number : numbers) {
            if (number == targetNumber) {
                count++;
            }
        }

        // 출력
        writer.write(String.valueOf(count));
        writer.close();
    }
}
