import java.util.Scanner;

public class GreatestOfThreeNumbers {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int first = scanner.nextInt();
            int second = scanner.nextInt();
            int third = scanner.nextInt();
            System.out.println(Math.max(first, Math.max(second, third)));
        }
    }
}
