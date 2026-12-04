import java.util.Scanner;

public class ArithmeticCalculatorSwitch {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            double first = scanner.nextDouble();
            char operator = scanner.next().charAt(0);
            double second = scanner.nextDouble();

            switch (operator) {
                case '+' -> System.out.println(first + second);
                case '-' -> System.out.println(first - second);
                case '*' -> System.out.println(first * second);
                case '/' -> {
                    if (second == 0) {
                        System.out.println("Cannot divide by zero");
                    } else {
                        System.out.println(first / second);
                    }
                }
                case '%' -> {
                    if (second == 0) {
                        System.out.println("Cannot divide by zero");
                    } else {
                        System.out.println(first % second);
                    }
                }
                default -> System.out.println("Invalid operator");
            }
        }
    }
}
