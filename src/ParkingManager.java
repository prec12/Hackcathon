import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

import vehicle.Vehicle;


public class ParkingManager {
	public ArrayList<ParkingLot> parkingLots = new ArrayList<ParkingLot>();
	private Map<String, ParkingSpot> occupiedSpots = new HashMap();

	public ParkingManager() {
		ParkingLot p1 = new ParkingLot("P1", 1, 45, 34, 12);
		ParkingLot p2 = new ParkingLot("P2", 2, 12, 3, 1);
		ParkingLot p3 = new ParkingLot("P3", 3, 85, 43, 18);
		parkingLots.add(p1);
		parkingLots.add(p2);
		parkingLots.add(p3);
	}
	
	
	public void FindSpot(Vehicle vehicle) throws InterruptedException, ExecutionException, NoSpotAvaliable {
		
		ArrayList<CompletableFuture<ArrayList<ParkingSpot>>> futures = new ArrayList<CompletableFuture<ArrayList<ParkingSpot>>>();
		ArrayList<ParkingSpot> avaliableSpots = new ArrayList<ParkingSpot>();
		
		for (ParkingLot lot : this.parkingLots) {
			CompletableFuture<ArrayList<ParkingSpot>> future = CompletableFuture.supplyAsync(() -> {
				return lot.GetAvaliableSpots(vehicle.getVehicleSize());
			});
			futures.add(future);
		}
		
		// wait for threads to finish
		for (CompletableFuture future : futures) {
			ArrayList<ParkingSpot> spots = (ArrayList<ParkingSpot>) future.get();
			avaliableSpots.addAll(spots);
		}
		
		if (avaliableSpots.isEmpty()) {
			System.out.println("No spots avaliable.");
			return;
		}
		
		System.out.println("Parking spot found");
		ParkingSpot chosenSpot = avaliableSpots.get(0);
		System.out.println("Your spot is in lot " + chosenSpot.getLotName());
		
		// occupy the spot
		chosenSpot.EnterSpot(vehicle);
		this.occupiedSpots.put(vehicle.getPlate(), chosenSpot);
		
	}
	
}
