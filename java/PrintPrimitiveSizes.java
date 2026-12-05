import java.util.Scanner;

public class PrintPrimitiveSizes {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Press Enter to display the primitive sizes: ");
            scanner.nextLine();
            System.out.println("char: " + Character.BYTES + " bytes");
            System.out.println("int: " + Integer.BYTES + " bytes");
            System.out.println("float: " + Float.BYTES + " bytes");
            System.out.println("double: " + Double.BYTES + " bytes");
        }
    }
}
