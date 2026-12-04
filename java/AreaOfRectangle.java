import java.util.Scanner;

public class AreaOfRectangle {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            double length = scanner.nextDouble();
            double width = scanner.nextDouble();
            System.out.println(length * width);
        }
    }
}
