import java.util.Scanner;

public class HollowGridPatterns {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter grid size n (an odd number is recommended): ");
            int size = scanner.nextInt();
            if (size < 1) {
                System.out.println("Grid size must be positive");
                return;
            }

            System.out.print("Enter pattern number (1-18), or 0 to print all: ");
            int choice = scanner.nextInt();
            if (choice < 0 || choice > 18) {
                System.out.println("Pattern number must be from 1 to 18, or 0 for all");
                return;
            }

            if (choice == 0) {
                for (int pattern = 1; pattern <= 18; pattern++) {
                    System.out.println("Pattern " + pattern + ":");
                    printPattern(size, pattern);
                    if (pattern < 18) {
                        System.out.println();
                    }
                }
            } else {
                System.out.println("Pattern " + choice + ":");
                printPattern(size, choice);
            }
        }
    }

    private static void printPattern(int size, int pattern) {
        for (int row = 1; row <= size; row++) {
            for (int column = 1; column <= size; column++) {
                boolean onTop = row == 1;
                boolean onBottom = row == size;
                boolean onLeft = column == 1;
                boolean onRight = column == size;
                boolean onMainDiagonal = row == column;
                boolean onOtherDiagonal = row + column == size + 1;
                boolean printStar;

                switch (pattern) {
                    case 1 -> printStar = onLeft || onBottom || onMainDiagonal;
                    case 2 -> printStar = onRight || onBottom || onOtherDiagonal;
                    case 3 -> printStar = onTop || onLeft || onOtherDiagonal;
                    case 4 -> printStar = onTop || onRight || onMainDiagonal;
                    case 5 -> printStar = onLeft || onBottom || onOtherDiagonal;
                    case 6 -> printStar = onTop || onRight || onOtherDiagonal;
                    case 7 -> printStar = onTop || onLeft || onMainDiagonal;
                    case 8 -> printStar = onBottom || onRight || onMainDiagonal;
                    case 9 -> printStar = onLeft || onBottom || onMainDiagonal || onOtherDiagonal;
                    case 10 -> printStar = onTop || onRight || onMainDiagonal || onOtherDiagonal;
                    case 11 -> printStar = onTop || onLeft || onMainDiagonal || onOtherDiagonal;
                    case 12 -> printStar = onBottom || onRight || onMainDiagonal || onOtherDiagonal;
                    case 13 -> printStar = onLeft || onMainDiagonal || onOtherDiagonal;
                    case 14 -> printStar = onRight || onMainDiagonal || onOtherDiagonal;
                    case 15 -> printStar = onTop || onMainDiagonal || onOtherDiagonal;
                    case 16 -> printStar = onBottom || onMainDiagonal || onOtherDiagonal;
                    case 17 -> printStar = onLeft || onRight || onMainDiagonal || onOtherDiagonal;
                    case 18 -> printStar = onTop || onBottom || onMainDiagonal || onOtherDiagonal;
                    default -> {
                        System.out.println("Invalid pattern number");
                        return;
                    }
                }

                if (printStar) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
