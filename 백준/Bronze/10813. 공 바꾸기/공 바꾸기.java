import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        // 바구니 개수, 공을 바꾸는 횟수 변수 생성

        // 바꿀 바구니 두개 i, j 변수

        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out
        ));
        StringTokenizer tokenizer = new StringTokenizer(reader.readLine());

        int basketCount = Integer.parseInt(tokenizer.nextToken());
        int ballChangeCount = Integer.parseInt(tokenizer.nextToken());

        // 바구니와 공 생성
        int[] baskets = new int[basketCount];
        for (int i = 0; i < baskets.length; i++) {
            baskets[i] = i + 1;
        }

        for (int i = 1; i <= ballChangeCount; i++) {
            tokenizer = new StringTokenizer(reader.readLine());
            int firstChangeBasket = Integer.parseInt(tokenizer.nextToken()) - 1;
            int secondChangeBasket = Integer.parseInt(tokenizer.nextToken()) - 1;
            int temp = baskets[firstChangeBasket];
            baskets[firstChangeBasket] = baskets[secondChangeBasket];
            baskets[secondChangeBasket] = temp;
        }
        reader.close();

        for (int basket : baskets) {
            writer.write(basket + " ");
        }
        writer.close();
    }
}
