import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {

        // 바구니 개수 N개, 공을 넣는 행위 M번 입력
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer tokenizer = new StringTokenizer(reader.readLine());

        int basketCount = Integer.parseInt(tokenizer.nextToken());
        int operationCount = Integer.parseInt(tokenizer.nextToken());

        // 바구니 생성, 배열 이용
        int[] baskets = new int[basketCount];

        // M번 공을 넣기
        for (int i = 1; i <= operationCount; i++) {
            // 바구니 시작 번호, 바구니 끝 번호, 바구니에 넣을 공 번호 입력 받기
            StringTokenizer line = new StringTokenizer(reader.readLine());
            int startBasket = Integer.parseInt(line.nextToken());
            int endBasket = Integer.parseInt(line.nextToken());
            int ballNumber = Integer.parseInt(line.nextToken());

            // 새당 번호의 바구니에 공 넣기
            for (int p = startBasket - 1; p < endBasket; p++) {
                baskets[p] = ballNumber;
            }
        }
        reader.close();

        // 결과물 출력
        for (int baguni : baskets) {
            writer.write(baguni + " ");
        }
        writer.close();
    }
}
