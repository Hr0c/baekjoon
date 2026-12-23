import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        while (true) {
            String line = reader.readLine();

            if (line == null) {
                break;
            }

            StringTokenizer tokenizer = new StringTokenizer(line);

            int a = Integer.parseInt(tokenizer.nextToken());
            int b = Integer.parseInt(tokenizer.nextToken());

            writer.write(String.valueOf(a+b));
            writer.newLine();
        }

        reader.close();
        writer.close();
    }
}
