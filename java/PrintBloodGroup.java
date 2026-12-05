import java.util.Scanner;

public class PrintBloodGroup {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter your blood group: ");
            System.out.println(scanner.next());
        }
    }
}
