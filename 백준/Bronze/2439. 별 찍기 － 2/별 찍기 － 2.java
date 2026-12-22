import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int rowCount = Integer.parseInt(reader.readLine());
        reader.close();

        for (int row = 1; row <= rowCount; row++) {
            writer.write(" ".repeat(rowCount-row));
            writer.write("*".repeat(row));
            writer.newLine();
        }
        writer.close();


    }
}
