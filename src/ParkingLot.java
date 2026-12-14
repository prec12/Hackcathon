import java.util.ArrayList;

public class ParkingLot {
	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public ArrayList<ParkingSpot> getParkingSpots() {
		return ParkingSpots;
	}


	public void setParkingSpots(ArrayList<ParkingSpot> parkingSpots) {
		ParkingSpots = parkingSpots;
	}


	public String name;
	public int id;
	
	public ArrayList<ParkingSpot> ParkingSpots;
	
	
	public ArrayList<ParkingSpot> GetAvaliableSpots(Size ) {
		ArrayList<ParkingSpot> avaliableSpots = new ArrayList<ParkingSpot>();
		for (ParkingSpot parkingSpot : ParkingSpots) {
			if (parkingSpot.getAvaliable()) {
				avaliableSpots.add(parkingSpot);
			}
		}
		return avaliableSpots;
	};
}
