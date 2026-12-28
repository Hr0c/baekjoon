import java.io.*;

public class Main {
    private static final int DIVISOR = 42;

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int[] numbers = new int[10];

        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = Integer.parseInt(reader.readLine());
            numbers[i] %= DIVISOR;

        }
        reader.close();

        int count = 0;
        for (int i = 0; i < numbers.length; i++) {
            for (int j = i; j < numbers.length; j++) {
                if (i != j && numbers[i] == numbers[j]) {
                    numbers[j] = -1;
                }
            }
            if (numbers[i] != -1) {
                count++;
            }
        }

        writer.write(String.valueOf(count));
        writer.close();
    }

}
