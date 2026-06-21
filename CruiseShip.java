import java.util.ArrayList;
import java.util.Random;

class Passenger {
    private String name;
    private String boardingLocation;
    private String disembarkLocation;
    boolean isSick;

    public Passenger(String name, String boardingLocation, String disembarkLocation, boolean isSick) {
        this.name = name;
        this.boardingLocation = boardingLocation;
        this.disembarkLocation = disembarkLocation;
        this.isSick = isSick;
    }

    public boolean getIsSick() {
        return isSick;
    }

    public void setIsSick(boolean isSick) {
        this.isSick = isSick;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBoardingLocation() {
        return boardingLocation;
    }

    public void setBoardingLocation(String boardingLocation) {
        this.boardingLocation = boardingLocation;
    }

    public String getDisembarkLocation() {
        return disembarkLocation;
    }

    public void setDisembarkLocation(String disembarkLocation) {
        this.disembarkLocation = disembarkLocation;
    }

    public String toString() {
        return name + " boards at " + this.boardingLocation +
                " and leaves at " + this.disembarkLocation;
    }

    void getSick() {
    }

    Random random = new Random();
    int numberSick = random.nextInt(isSick.size() + 1);

    if(isSick==0)
    {
        return;
    }else{isSick>0 &&

    }

    void recover() {
    }

}

class CruiseShip {
    String shipName;
    int capacity;
    ArrayList<String> itinerary;
    String currentLocation;
    ArrayList<Passenger> passengers;
    int stopNumber;

    CruiseShip(String shipName, int capacity, ArrayList<String> itinerary) {
        this.shipName = shipName;
        this.capacity = capacity;
        this.itinerary = itinerary;
        this.stopNumber = 0;
        this.currentLocation = itinerary.get(stopNumber);
        this.passengers = new ArrayList<>();
    }

    void seedInitialCases(int n) {
    }

    void spreadBug() {
    }

    boolean boardPassenger(Passenger p) {
        if (currentLocation == p.getBoardingLocation()
                && passengers.size() < capacity) {
            passengers.add(p);
            return true;
        } else {
            return false;
        }
    }

    public void travelToNextStop() {
        if (stopNumber < itinerary.size() - 1) {
            stopNumber++;
            currentLocation = itinerary.get(stopNumber);
        }

        for (int i = passengers.size() - 1; i >= 0; i--) {// 이거 중요하니깐 확인,  0 보다 크거나 작다
            if (passengers.get(i).getDisembarkLocation() == currentLocation) {
                passengers.remove(i);
            }
        }
    }
}

class TestCruise {
    public static void main(String[] args) {
        ArrayList<String> itinerary = new ArrayList<>();
        itinerary.add("Sydney");
        itinerary.add("Brisbane");
        itinerary.add("Darwin");
        itinerary.add("Perth");
        itinerary.add("Adelaide");
        itinerary.add("Melbourne");
        itinerary.add("Sydney");

        Passenger p0 = new Passenger("Tim Ling", "Sydney", "Darwin", true);
        Passenger p1 = new Passenger("Big Ben", "Brisbane", "Sydney", true);

        CruiseShip ship = new CruiseShip("Super Cruise", 10, itinerary);

        ship.boardPassenger(p0);
        ship.travelToNextStop(); // Brisbane

        ship.boardPassenger(p1);

        ship.travelToNextStop(); // Darwin
        ship.travelToNextStop(); // Perth
        ship.travelToNextStop(); // Adelaide
        ship.travelToNextStop(); // Melbourne
        ship.travelToNextStop(); // Sydney
    }
}