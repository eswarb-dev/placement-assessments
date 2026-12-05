import java.util.Scanner;

public class SquareOrRectangleFromFourSides {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double first = scanner.nextDouble();
            double second = scanner.nextDouble();
            double third = scanner.nextDouble();
            double fourth = scanner.nextDouble();
            if (first <= 0 || second <= 0 || third <= 0 || fourth <= 0) {
                System.out.println("Neither");
            } else if (first == second && second == third && third == fourth) {
                System.out.println("Square");
            } else if ((first == second && third == fourth)
                    || (first == third && second == fourth)
                    || (first == fourth && second == third)) {
                System.out.println("Rectangle");
            } else {
                System.out.println("Neither");
            }
        }
    }
}
