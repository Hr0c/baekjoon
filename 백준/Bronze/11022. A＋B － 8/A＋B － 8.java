import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // 테스트 케이스 입력 받기
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int testCaseCount = Integer.parseInt(reader.readLine());
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        // 테스트 케이스 별 계산 및 출력
        for (int caseNumber = 1; caseNumber <= testCaseCount; caseNumber++) {
            StringTokenizer tokenizer = new StringTokenizer(reader.readLine());
            int a = Integer.parseInt(tokenizer.nextToken());
            int b = Integer.parseInt(tokenizer.nextToken());
            writer.write("Case #" + caseNumber + ": " + a + " + " + b + " = " + (a + b) + "\n");
//            writer.newLine();
        }
//        writer.flush();
        reader.close();
        writer.close();
    }
}
