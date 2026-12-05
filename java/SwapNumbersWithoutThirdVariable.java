import java.util.Scanner;

public class SwapNumbersWithoutThirdVariable {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int first = scanner.nextInt();
            int second = scanner.nextInt();

            first ^= second;
            second ^= first;
            first ^= second;

            System.out.println(first + " " + second);
        }
    }
}
