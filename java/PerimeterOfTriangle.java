import java.util.Scanner;

public class PerimeterOfTriangle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double firstSide = scanner.nextDouble();
        double secondSide = scanner.nextDouble();
        double thirdSide = scanner.nextDouble();
        System.out.println(firstSide + secondSide + thirdSide);
    }
}
