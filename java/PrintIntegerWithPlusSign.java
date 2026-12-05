import java.util.Scanner;

public class PrintIntegerWithPlusSign {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter an integer: ");
            System.out.printf("%+d%n", scanner.nextInt());
        }
    }
}
