import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int testcaseCount = Integer.parseInt(reader.readLine());

        for (int i = 0; i < testcaseCount; i++) {
            StringTokenizer tokenizer = new StringTokenizer(reader.readLine());
            int repeatCount = Integer.parseInt(tokenizer.nextToken());
            String word = tokenizer.nextToken();


            for (int j = 0; j < word.length(); j++) {
                for (int k = 0; k < repeatCount; k++) {
                    writer.write(word.charAt(j));
                }
            }
            writer.newLine();
        }

        reader.close();

        writer.close();
    }


}

