import java.util.Scanner;

public class GreatestOfTwoNumbers {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int first = scanner.nextInt();
            int second = scanner.nextInt();
            if (first > second) {
                System.out.println(first);
            } else {
                System.out.println(second);
            }
        }
    }
}
