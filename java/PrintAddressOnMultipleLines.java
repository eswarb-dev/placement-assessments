import java.util.Scanner;

public class PrintAddressOnMultipleLines {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter street, city, and country on separate lines: ");
            String street = scanner.nextLine();
            String city = scanner.nextLine();
            String country = scanner.nextLine();
            System.out.println(street + "\n" + city + "\n" + country);
        }
    }
}
