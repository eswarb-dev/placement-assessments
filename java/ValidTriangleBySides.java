import java.util.Scanner;

public class ValidTriangleBySides {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double first = scanner.nextDouble();
            double second = scanner.nextDouble();
            double third = scanner.nextDouble();
            boolean valid = first > 0 && second > 0 && third > 0
                    && first + second > third && first + third > second && second + third > first;
            System.out.println(valid ? "Valid triangle" : "Not a valid triangle");
        }
    }
}
