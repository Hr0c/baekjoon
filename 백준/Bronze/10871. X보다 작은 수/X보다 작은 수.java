import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String firstLine = reader.readLine();
        StringTokenizer tokenizer = new StringTokenizer(firstLine);

        int n = Integer.parseInt(tokenizer.nextToken());
        int target = Integer.parseInt(tokenizer.nextToken());

        int[] numbers = new int[n];
        tokenizer = new StringTokenizer(reader.readLine());
        reader.close();

        for (int i = 0; i < n; i++) {
            numbers[i] = Integer.parseInt(tokenizer.nextToken());
        }

        for (int number : numbers) {
            if (number < target) {
                writer.write(String.valueOf(number) + " ");
            }
        }

        writer.close();
    }
}
