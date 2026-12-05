import java.util.Scanner;

public class SameLastDigit {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int first = scanner.nextInt();
            int second = scanner.nextInt();
            if (Math.abs(first % 10) == Math.abs(second % 10)) {
                System.out.println("Yes");
            } else {
                System.out.println("No");
            }
        }
    }
}
