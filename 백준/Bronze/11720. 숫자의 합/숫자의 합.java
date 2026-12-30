import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int numberCount = Integer.parseInt(reader.readLine());
        String numbers = reader.readLine();

        reader.close();

        int sum = 0;
        for (int i = 0; i < numberCount; i++) {
            sum += numbers.charAt(i) - '0'; // 글자 0> 숫자
        }

        writer.write(String.valueOf(sum));
        writer.close();
        }
    }

