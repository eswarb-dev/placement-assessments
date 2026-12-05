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

            char grade;
            switch (marks / 10) {
                case 10:
                case 9:
                    grade = 'A';
                    break;
                case 8:
                case 7:
                    grade = 'B';
                    break;
                case 6:
                case 5:
                    grade = 'C';
                    break;
                default:
                    grade = 'F';
            }

            if (grade == 'F') {
                System.out.println("Fail");
            } else {
                System.out.println(grade);
            }
        }
    }
}
