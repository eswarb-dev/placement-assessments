import java.util.Scanner;

public class FactorialOfN {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int n = scanner.nextInt();
            if (n < 0) {
                System.out.println("Enter a non-negative number");
                return;
            }
            if (n > 20) {
                System.out.println("Enter a number no greater than 20");
                return;
            }

            long factorial = 1;
            for (int number = 1; number <= n; number++) {
                factorial *= number;
            }
            System.out.println(factorial);
        }
    }
}
