import java.util.Scanner;

public class PrintRollNumberAndName {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter roll number and name: ");
            int rollNumber = scanner.nextInt();
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                name = scanner.nextLine().trim();
            }
            System.out.printf("Roll No: %d, Name: %s%n", rollNumber, name);
        }
    }
}
