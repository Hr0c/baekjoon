import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        StringTokenizer tokenizer = new StringTokenizer(reader.readLine());
        int basketCount = Integer.parseInt(tokenizer.nextToken());
        int changeCount = Integer.parseInt(tokenizer.nextToken());

        int[] baskets = new int[basketCount];
        for (int i = 0; i < baskets.length; i++) {
            baskets[i] = i + 1;
        }

        for (int i = 0; i < changeCount; i++) {
            tokenizer = new StringTokenizer(reader.readLine());

            int startBasket = Integer.parseInt(tokenizer.nextToken());
            int endBasket = Integer.parseInt(tokenizer.nextToken());

            // 바구니 순서를 역순으로 계산
            for (int j = 0; j <= (endBasket-startBasket)/2; j++) {
                int temp = baskets[startBasket - 1 + j];
                baskets[startBasket - 1 + j] = baskets[endBasket - 1 - j];
                baskets[endBasket - 1 - j] = temp;
            }

        }
        reader.close();

        for (int basket : baskets) {
            writer.write(String.valueOf(basket + " "));
        }

        writer.close();

    }

}
