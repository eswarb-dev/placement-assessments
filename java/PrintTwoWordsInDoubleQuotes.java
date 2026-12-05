import java.util.Scanner;

public class PrintTwoWordsInDoubleQuotes {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter two words: ");
            String first = scanner.next();
            String second = scanner.next();
            System.out.printf("\"%s\" \"%s\"%n", first, second);
        }
    }
}
