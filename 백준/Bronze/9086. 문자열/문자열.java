import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int testcase = Integer.parseInt(reader.readLine());

        for (int i = 0; i < testcase; i++) {
            String line = reader.readLine();
                writer.write(line.charAt(0));
                writer.write(line.charAt(line.length()-1));
                writer.newLine();
        }

        reader.close();
        writer.close();
    }
}
