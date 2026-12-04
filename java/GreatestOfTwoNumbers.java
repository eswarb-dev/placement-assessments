import java.util.Scanner;

public class GreatestOfTwoNumbers {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int first = scanner.nextInt();
            int second = scanner.nextInt();
            System.out.println(Math.max(first, second));
        }
    }
}
