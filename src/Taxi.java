import java.util.ArrayList;
import java.util.List;

public class Taxi {
    private int taxiId;
    private char currentSpot;
    private int freeTime;
    private int earn;
    private List<Booking> booking;

    public Taxi(int taxiId){
        this.taxiId = taxiId;
        this.currentSpot = 'A';
        this.freeTime = 0;
        this.booking = new ArrayList<>();
    }
    public boolean isFree(int pickUpTime, char pickUpLocation){
        int travelLocation = Math.abs(currentSpot - pickUpLocation);
        if(freeTime + travelLocation <= pickUpTime){
            return true;
        }
        return false;
    }
    public void assignBooking(Booking book){
        booking.add(book);
    }
    public int getTaxiId() {
        return taxiId;
    }

    public char getCurrentSpot() {
        return currentSpot;
    }

    public int getFreeTime() {
        return freeTime;
    }

    public List<Booking> getBooking() {
        return booking;
    }

    public int getEarn() {
        return earn;
    }

    public void setEarn(int earn) {
        this.earn += earn;
    }

    public void setFreeTime(int freeTime) {
        this.freeTime = freeTime;
    }

    public void setCurrentSpot(char currentSpot) {
        this.currentSpot = currentSpot;
    }
}
