import java.util.Scanner;

public class PrintFiveSubjectMarks {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter marks for five subjects: ");
            for (int subject = 0; subject < 5; subject++) {
                System.out.println(scanner.nextInt());
            }
        }
    }
}
