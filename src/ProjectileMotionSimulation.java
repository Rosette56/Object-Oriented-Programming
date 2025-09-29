
import java.util.Scanner;

public class ProjectileMotionSimulation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Constants
        final double g = 9.8; // acceleration due to gravity (m/s^2)

        // User input
        System.out.print("Enter the initial velocity (m/s): ");
        double v0 = input.nextDouble();

        System.out.print("Enter the launch angle (degrees): ");
        double angleDeg = input.nextDouble();

        // Convert angle to radians
        double angleRad = Math.toRadians(angleDeg);

        // Resolve velocity components
        double v0x = v0 * Math.cos(angleRad);
        double v0y = v0 * Math.sin(angleRad);

        // Calculations
        double timeOfFlight = (2 * v0y) / g;
        double maxHeight = (v0y * v0y) / (2 * g);
        double range = v0x * timeOfFlight;

        // Display results
        System.out.println("\n=== Projectile Motion Results ===");
        System.out.printf("Time of Flight: %.2f seconds%n", timeOfFlight);
        System.out.printf("Maximum Height: %.2f meters%n", maxHeight);
        System.out.printf("Horizontal Range: %.2f meters%n", range);

        input.close();
    }
}
