import java.util.Scanner;

public class CharactersEqual {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            char first = scanner.next().charAt(0);
            char second = scanner.next().charAt(0);
            System.out.println(first == second ? "Equal" : "Not equal");
        }
    }
}
