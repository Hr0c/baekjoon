import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int n = Integer.parseInt(reader.readLine());
        int[] numbers = new int[n];
        StringTokenizer tokenizer = new StringTokenizer(reader.readLine());
        reader.close();

        for (int i = 0; i < n; i++) {
            numbers[i] = Integer.parseInt(tokenizer.nextToken());
        }

        writer.write(findMin(numbers) + " " + findMax(numbers));
        writer.close();
    }

    private static int findMax(int[] numbers) {
        int max = numbers[0];
        for (int number : numbers) {
            max = Math.max(max, number);
        }
        return max;
    }

    private static int findMin(int[] numbers) {
        int min = numbers[0];
        for (int number : numbers) {
            min = Math.min(min, number);
        }
        return min;
    }
}
