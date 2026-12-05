import java.util.Scanner;

public class SmallestOfThreeNumbers {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            int first = scanner.nextInt();
            int second = scanner.nextInt();
            int third = scanner.nextInt();
            int smallest = first;
            if (second < smallest) {
                smallest = second;
            }
            if (third < smallest) {
                smallest = third;
            }
            System.out.println(smallest);
        }
    }
}
