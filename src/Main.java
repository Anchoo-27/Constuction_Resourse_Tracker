import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String material;
        int quantity = 0;
        String transport;
        int distance = 0;
        double emissionFactor = 0.0;

        System.out.println("---- Infrastructure Emission Tracker ----");

        // Get material name
        System.out.print("Enter material type (e.g., Concrete, Steel): ");
        material = scanner.nextLine();

        // Get quantity with validation
        System.out.print("Enter quantity (in tons): ");
        while (true) {
            try {
                quantity = scanner.nextInt();
                if (quantity <= 0) throw new InputMismatchException();
                break;
            } catch (InputMismatchException e) {
                System.out.print("Invalid input. Enter a positive whole number: ");
                scanner.next(); // clear invalid input
            }
        }

        // Get transport method
        scanner.nextLine(); // clear buffer
        System.out.print("Enter transport method (Truck or Train): ");
        transport = scanner.nextLine();

        // Assign emission factor based on transport
        if (transport.equalsIgnoreCase("Truck")) {
            emissionFactor = 0.15;
        } else if (transport.equalsIgnoreCase("Train")) {
            emissionFactor = 0.08;
        } else {
            System.out.println("Unknown transport method. Defaulting to Truck.");
            emissionFactor = 0.15;
            transport = "Truck";
        }

        // Get distance with validation
        System.out.print("Enter distance (in km): ");
        while (true) {
            try {
                distance = scanner.nextInt();
                if (distance <= 0) throw new InputMismatchException();
                break;
            } catch (InputMismatchException e) {
                System.out.print("Invalid input. Enter a positive whole number: ");
                scanner.next();
            }
        }

        // Calculate emissions
        double emissions = quantity * distance * emissionFactor;

        // Display results
        System.out.println("\n----- Emission Report -----");
        System.out.println("Material: " + material);
        System.out.println("Quantity: " + quantity + " tons");
        System.out.println("Transport Method: " + transport);
        System.out.println("Distance: " + distance + " km");
        System.out.println("Estimated CO₂ Emissions: " + emissions + " kg");
        System.out.println("----------------------------");

        // Save to file
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("emission_log.txt", true))) {
            writer.write(material + "," + quantity + "," + transport + "," + distance + "," + emissions + "\n");
            System.out.println("Report saved to emission_log.txt");
        } catch (IOException e) {
            System.out.println("Error writing to file.");
        }

        scanner.close();
    }
}
