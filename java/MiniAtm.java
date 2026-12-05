import java.util.Scanner;

public class MiniAtm {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double balance = scanner.nextDouble();
            int choice = scanner.nextInt();

            if (balance < 0) {
                System.out.println("Invalid balance");
                return;
            }

            switch (choice) {
                case 1:
                    System.out.println(balance);
                    break;
                case 2: {
                    double amount = scanner.nextDouble();
                    if (amount <= 0) {
                        System.out.println("Invalid amount");
                    } else {
                        System.out.println("New balance: " + (balance + amount));
                    }
                    break;
                }
                case 3: {
                    double amount = scanner.nextDouble();
                    if (amount <= 0) {
                        System.out.println("Invalid amount");
                    } else if (amount > balance) {
                        System.out.println("Insufficient funds");
                    } else {
                        System.out.println("New balance: " + (balance - amount));
                    }
                    break;
                }
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
