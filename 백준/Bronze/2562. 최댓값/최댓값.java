import java.io.*;

public class Main {
    private static final int NUMBER_COUNT = 9;
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int[] numbers = new int[NUMBER_COUNT];

        for (int i = 0; i < NUMBER_COUNT; i++) {
            numbers[i] = Integer.parseInt(reader.readLine());
        }
        reader.close();
        
        int max = findMax(numbers);
        writer.write(String.valueOf(max));
        writer.newLine();
        writer.write(String.valueOf(findPosition(numbers, max)));
        writer.close();
    }

    private static int findPosition(int[] numbers, int max) {
        int count = 0;
        for (int number : numbers) {
            count++;
            if (max == number) {
                break;
            }
        }
        return count;
    }

    private static int findMax(int[] numbers) {
        int max = numbers[0];
        for (int number : numbers) {
            max = Math.max(max, number);
        }
        return max;
    }
}
