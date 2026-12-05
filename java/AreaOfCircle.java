import java.util.Scanner;

public class AreaOfCircle {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double radius = scanner.nextDouble();
            System.out.println(Math.PI * radius * radius);
        }
    }
}
