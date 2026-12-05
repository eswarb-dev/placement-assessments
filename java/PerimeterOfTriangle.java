import java.util.Scanner;

public class PerimeterOfTriangle {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double firstSide = scanner.nextDouble();
            double secondSide = scanner.nextDouble();
            double thirdSide = scanner.nextDouble();
            System.out.println(firstSide + secondSide + thirdSide);
        }
    }
}
