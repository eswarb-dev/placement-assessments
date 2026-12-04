import java.util.Scanner;

public class PerimeterOfSquare {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            double side = scanner.nextDouble();
            System.out.println(4 * side);
        }
    }
}
