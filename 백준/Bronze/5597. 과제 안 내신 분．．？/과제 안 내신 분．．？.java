import java.io.*;

public class Main {
    private final static int STUDENT_COUNT = 30;
    private final static int SUBMITTED_COUNT = 28;

    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        boolean[] isStudentSubmitted = readSubmitted(reader);
        reader.close();

        for (int i = 1; i < isStudentSubmitted.length; i++) {
            if (!isStudentSubmitted[i]) {
                writer.write(String.valueOf(i));
                writer.newLine();
            }
        }

        writer.close();
    }

    private static boolean[] readSubmitted(BufferedReader reader) throws IOException {
        boolean[] isStudentSubmitted = new boolean[STUDENT_COUNT + 1];
        for (int i = 0; i < SUBMITTED_COUNT; i++) {
            int submitted = Integer.parseInt(reader.readLine());
            isStudentSubmitted[submitted] = true;
        }
        return isStudentSubmitted;
    }
}
