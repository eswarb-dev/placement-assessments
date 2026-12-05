import java.util.Arrays;
import java.util.Scanner;

public class RightAngledTriangle {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Enter the required input value(s): ");
            double[] sides = {scanner.nextDouble(), scanner.nextDouble(), scanner.nextDouble()};
            Arrays.sort(sides);
            double firstSquared = sides[0] * sides[0];
            double secondSquared = sides[1] * sides[1];
            double hypotenuseSquared = sides[2] * sides[2];
            boolean validTriangle = sides[0] > 0 && sides[0] + sides[1] > sides[2];
            boolean rightAngled = Math.abs(firstSquared + secondSquared - hypotenuseSquared)
                    <= 1e-9 * Math.max(1.0, hypotenuseSquared);
            System.out.println(validTriangle && rightAngled ? "Right-angled" : "Not right-angled");
        }
    }
}
