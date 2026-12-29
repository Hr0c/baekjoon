import java.io.*;
import java.util.StringTokenizer;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int subjectCount = Integer.parseInt(reader.readLine());

        StringTokenizer tokenizer = new StringTokenizer(reader.readLine());

        int[] grades = new int[subjectCount];

        int max = 0;
        double sum = 0;

        for (int i = 0; i < grades.length; i++) {
            grades[i] = Integer.parseInt(tokenizer.nextToken());
            max = Math.max(max, grades[i]);
        }

        for (int i = 0; i < grades.length; i++) {
            sum += (double) grades[i] / max * 100;
        }
        double average = sum / subjectCount;
        reader.close();

        writer.write(String.valueOf(average));
        writer.close();




    }
}
