import java.util.Scanner;

public class SwapNumbersUsingThirdVariable {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int first = scanner.nextInt();
            int second = scanner.nextInt();

            int temporary = first;
            first = second;
            second = temporary;

            System.out.println(first + " " + second);
        }
    }
}
