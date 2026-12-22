import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int n = Integer.parseInt(reader.readLine());
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));
        reader.close();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                writer.write("*");
            }
            writer.newLine();
        }
        writer.close();
    }
}
