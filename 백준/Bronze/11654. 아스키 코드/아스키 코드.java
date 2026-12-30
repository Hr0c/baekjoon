import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int asciiCode = reader.readLine().charAt(0);
        reader.close();

        writer.write(String.valueOf(asciiCode));
        writer.close();
    }

}
