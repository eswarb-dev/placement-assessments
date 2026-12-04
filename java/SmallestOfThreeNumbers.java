import java.util.Scanner;

public class SmallestOfThreeNumbers {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int first = scanner.nextInt();
            int second = scanner.nextInt();
            int third = scanner.nextInt();
            System.out.println(Math.min(first, Math.min(second, third)));
        }
    }
}
