import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String string = reader.readLine();
        reader.close();

        StringTokenizer tokenizer = new StringTokenizer(string);
        writer.write(String.valueOf(tokenizer.countTokens()));
        writer.close();
    }

}

