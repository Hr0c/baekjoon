
import java.io.*;

public class Main {
    final static int ASCII_CODE_A = 97;
    final static int ASCII_CODE_Z = 122;

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String word = reader.readLine();
        reader.close();

        for (int i = 'a'; i < 'z' + 1; i++) {
            writer.write(word.indexOf(i) + " ");
        }

//        for (char letter = 'a'; letter <= 'z'; letter++) {
//            writer.write(word.indexOf(letter) + " ");
//        }
//
        writer.close();
    }
}

