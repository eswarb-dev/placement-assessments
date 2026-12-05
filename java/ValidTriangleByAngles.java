import java.util.Scanner;

public class ValidTriangleByAngles {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int first = scanner.nextInt();
            int second = scanner.nextInt();
            int third = scanner.nextInt();
            boolean valid = first > 0 && second > 0 && third > 0
                    && first + second + third == 180;
            if (valid) {
                System.out.println("Valid triangle");
            } else {
                System.out.println("Not a valid triangle");
            }
        }
    }
}
