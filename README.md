Project Description - Smart Parking Allocation System. This system takes a user's vehicle license plate and vehicle size. It then searches concurrently for available spots within three separate parking lots. When an available spot is found the system returns the parking lot and spot number.

Project Language - Java. We chose java because it is an object oriented programming language with a simple concurrency implementation. Our programming benefits from an object oriented approach.

Classes:
ParkingSystem - Main class, asks user to enter vehicle information
ParkingSpot - Parking spot class, holds its size, whether it is occupied, and its number and parking lot
ParkingLot - Parking lot class, holds an array of parking spots 
ParkingManager - is concurrent, it will search for an available parking spots based on vehicle size and return a string based with parking spot and lot.
Vehicle - vehicle object holds the vehicles license plate and size

ParkingManager is our parallel component that searches for an available spot using the CompletableFuture class from java.

Custom exception classes:
InvalidVehicleData
InvalidSpotData
NoSpotAvailable

This program uses try catch blocks to handle exceptions.

This is an eclipse project. Download and import into eclipse to run. 

