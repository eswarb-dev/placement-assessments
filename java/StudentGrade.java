import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int marks = scanner.nextInt();
            if (marks < 0 || marks > 100) {
                System.out.println("Invalid marks");
                return;
            }

            char grade = switch (marks / 10) {
                case 10, 9 -> 'A';
                case 8, 7 -> 'B';
                case 6, 5 -> 'C';
                default -> 'F';
            };
            System.out.println(grade == 'F' ? "Fail" : grade);
        }
    }
}
