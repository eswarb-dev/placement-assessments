import java.util.Scanner;

public class SwapNumbersUsingThirdVariable {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int first = scanner.nextInt();
            int second = scanner.nextInt();

            int temporary = first;
            first = second;
            second = temporary;

            System.out.println(first + " " + second);
        }
    }
}
