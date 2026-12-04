import java.util.Scanner;

public class ProductSign {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int first = scanner.nextInt();
            int second = scanner.nextInt();
            if (first == 0 || second == 0) {
                System.out.println("Zero");
            } else if ((first < 0) == (second < 0)) {
                System.out.println("Positive");
            } else {
                System.out.println("Negative");
            }
        }
    }
}
