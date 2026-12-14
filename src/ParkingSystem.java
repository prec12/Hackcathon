import java.util.Scanner;
import java.util.concurrent.ExecutionException;

import vehicle.InvalidVehicleData;
import vehicle.Vehicle;

public class ParkingSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Parking Lot Manager!");
        System.out.print("What is your license plate? ");
        String licensePlate = scanner.nextLine();

        System.out.print("Enter the size of your vehicle (SMALL, MEDIUM, LARGE): ");
        String vehicleSizeInput = scanner.nextLine().toUpperCase();
        Vehicle.Size vehicleSize;

        switch (vehicleSizeInput) {
            case "SMALL":
                vehicleSize = Vehicle.Size.SMALL;
                break;
            case "MEDIUM":
                vehicleSize = Vehicle.Size.MEDIUM;
                break;
            case "LARGE":
                vehicleSize = Vehicle.Size.LARGE;
                break;
            default:
                System.out.println("Invalid vehicle size.");
                scanner.close();
                return;
        }

        if (vehicleSize == Vehicle.Size.SMALL) {
            System.out.println("You can park in SMALL, MEDIUM, or LARGE spots.");
        } else if (vehicleSize == Vehicle.Size.MEDIUM) {
            System.out.println("You can park in MEDIUM or LARGE spots.");
        } else if (vehicleSize == Vehicle.Size.LARGE) {
            System.out.println("You can only park in LARGE spots.");
        }

        ParkingManager parkingManager = new ParkingManager();
        Vehicle vehicle = null;
		try {
			vehicle = new Vehicle(licensePlate, vehicleSizeInput);
		} catch (InvalidVehicleData e) {
			System.out.println("Error: " + e.getMessage());
		}

        try {
        	parkingManager.FindSpot(vehicle);
        } catch (ExecutionException e) {
            System.out.println("Error during parking execution: " + e.getMessage());
        } catch (NoSpotAvaliable e) {
            System.out.println("Error: The specified spot was not found.");
        } catch (InterruptedException e) {
        	System.out.println("Error during parking execution: " + e.getMessage());
		} finally {
            scanner.close();
        }
    }
}
