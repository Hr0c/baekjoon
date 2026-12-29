import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        String word = reader.readLine();
        int position = Integer.parseInt(reader.readLine());
        reader.close();

        // chatAt() : 문자열에서 글자 하나 꺼내기
        writer.write(word.charAt(position-1));
        writer.close();




    }
}
