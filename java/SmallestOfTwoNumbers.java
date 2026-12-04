import java.util.Scanner;

public class SmallestOfTwoNumbers {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int first = scanner.nextInt();
            int second = scanner.nextInt();
            System.out.println(Math.min(first, second));
        }
    }
}
