import java.util.Scanner;

public class PrintTwoNumbers {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter two numbers: ");
            System.out.println(scanner.nextInt());
            System.out.println(scanner.nextInt());
        }
    }
}
