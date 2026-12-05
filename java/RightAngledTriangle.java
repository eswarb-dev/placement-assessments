import java.util.Scanner;

public class RightAngledTriangle {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double firstSide = scanner.nextDouble();
            double secondSide = scanner.nextDouble();
            double thirdSide = scanner.nextDouble();

            double shortestSide = firstSide;
            double middleSide = secondSide;
            double longestSide = thirdSide;

            if (shortestSide > middleSide) {
                double temporary = shortestSide;
                shortestSide = middleSide;
                middleSide = temporary;
            }
            if (middleSide > longestSide) {
                double temporary = middleSide;
                middleSide = longestSide;
                longestSide = temporary;
            }
            if (shortestSide > middleSide) {
                double temporary = shortestSide;
                shortestSide = middleSide;
                middleSide = temporary;
            }

            boolean validTriangle = shortestSide > 0
                    && shortestSide + middleSide > longestSide;
            double sumOfShortSidesSquared = shortestSide * shortestSide + middleSide * middleSide;
            double longestSideSquared = longestSide * longestSide;
            double tolerance = 0.000000001;
            if (longestSideSquared > 1) {
                tolerance *= longestSideSquared;
            }
            boolean rightAngled = Math.abs(sumOfShortSidesSquared - longestSideSquared) <= tolerance;

            if (validTriangle && rightAngled) {
                System.out.println("Right-angled");
            } else {
                System.out.println("Not right-angled");
            }
        }
    }
}
