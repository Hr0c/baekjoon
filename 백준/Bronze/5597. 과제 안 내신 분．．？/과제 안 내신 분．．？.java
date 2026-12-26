import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(System.out));

        int[] studentNumbers = new int[28];
        int[] students = new int[30];

        for (int i = 0; i < students.length; i++) {
            students[i] = i + 1;
        }

        for (int i = 0; i < studentNumbers.length; i++) {
            studentNumbers[i] = Integer.parseInt(reader.readLine());
        }

        reader.close();

        for (int i = 0; i < studentNumbers.length; i++) {
            for (int j = 0; j < students.length; j++) {
                if (studentNumbers[i] == students[j]) {
                    students[j] = 0;
                }
            }
        }

        for (int student : students) {
            if (student != 0) {
                writer.write(String.valueOf(student));
                writer.newLine();
            }
        }
        writer.close();

    }
}
