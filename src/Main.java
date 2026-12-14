import java.util.Scanner;
import vehicle.Vehicle;
import parkinglot.ParkingLot;
import parkingSpot.ParkingSpot;

public class Main {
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

        ParkingLot parkingLot = new ParkingLot("Main Lot", 1, 5, 5, 5);
        Vehicle vehicle = new Vehicle(licensePlate, vehicleSize);

        try {
            ParkingSpot parkedSpot = parkingLot.park(vehicle);
            if (parkedSpot != null) {
                System.out.println("Your vehicle has been parked in spot ID: " + parkedSpot.getId());
            } else {
                System.out.println("No available spots for your vehicle size.");
            }
        } catch (InvalidVehicleSizeException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (ExecutionException e) {
            System.out.println("Error during parking execution: " + e.getMessage());
        } catch (NoSpotAvailableException e) {
            System.out.println("Error: No available spots for your vehicle size.");
        } catch (SpotAlreadyOccupiedException e) {
            System.out.println("Error: The selected spot is already occupied.");
        } catch (SpotNotFoundException e) {
            System.out.println("Error: The specified spot was not found.");
        } finally {
            scanner.close();
        }
    }
}
