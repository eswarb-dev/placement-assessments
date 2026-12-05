import java.util.Scanner;

public class PrintCharacterInSingleQuotes {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter a character: ");
            System.out.println("'" + scanner.next().charAt(0) + "'");
        }
    }
}
