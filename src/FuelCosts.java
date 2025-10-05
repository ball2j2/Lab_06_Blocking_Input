import java.util.Scanner;
public class FuelCosts {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double gallons = 0, mpg = 0, price = 0;
        boolean done = false;
        String trash;

        do {
            System.out.print("Enter gallons of gas in the tank: ");
            if (in.hasNextDouble()) {
                gallons = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("Invalid input: " + trash);
            }
        } while (!done);

        done = false;
        do {
            System.out.print("Enter fuel efficiency (miles per gallon): ");
            if (in.hasNextDouble()) {
                mpg = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("Invalid input. Try again.");
            }
        } while (!done);

        done = false;
        do {
            System.out.print("Enter price per gallon: ");
            if (in.hasNextDouble()) {
                price = in.nextDouble();
                in.nextLine();
                done = true;
            } else {
                trash = in.nextLine();
                System.out.println("Invalid input. Try again.");
            }
        } while (!done);

        // Calculations
        double costToDrive100 = (100 / mpg) * price;
        double range = gallons * mpg;

        // Show results
        System.out.println("\nCost to drive 100 miles: $" + costToDrive100);
        System.out.println("Range with a full tank: " + range + " miles");
    }
}


