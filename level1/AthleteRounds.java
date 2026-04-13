import java.util.Scanner;

public class AthleteRounds {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter side 1 of the park (meters): ");
        double s1 = scanner.nextDouble();
        System.out.print("Enter side 2 of the park (meters): ");
        double s2 = scanner.nextDouble();
        System.out.print("Enter side 3 of the park (meters): ");
        double s3 = scanner.nextDouble();

        // Method call
        double roundsNeeded = computeRounds(s1, s2, s3);

        System.out.printf("To complete a 5km run, the athlete must complete %.2f rounds.\n", roundsNeeded);
    }

    // Method to compute rounds needed for 5km (5000 meters)
    public static double computeRounds(double a, double b, double c) {
        double perimeter = a + b + c;
        double totalDistance = 5000; // 5km in meters
        return totalDistance / perimeter;
    }
}

