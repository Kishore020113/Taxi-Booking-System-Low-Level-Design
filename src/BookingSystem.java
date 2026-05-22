import java.util.ArrayList;
import java.util.List;

public class BookingSystem {
    List<Taxi> taxies;
    
    public BookingSystem(int num){
        taxies = new ArrayList<>();
        for(int i = 1;i <= num;i++){
            taxies.add(new Taxi(i));
        }
    }
    public void bookTaxi(Customer customer){
        Taxi taxi = getFreeTaxi(customer.getPickUpTime(), customer.getPickUpLocation());
        if(taxi == null){
            System.out.println("No Taxi is available right now");
            return;
        }
        int travelTime = Math.abs(customer.getPickUpLocation() - customer.getDropLocation());
        int dropTime = customer.getPickUpTime() + travelTime;
        int earning = calculateEarning(customer.getPickUpLocation(),customer.getDropLocation());
        Booking booking = new Booking(earning,dropTime,customer);

        taxi.assignBooking(booking);
        taxi.setEarn(earning);
        taxi.setFreeTime(dropTime);
        taxi.setCurrentSpot(customer.getDropLocation());
        System.out.println("Taxi-"+taxi.getTaxiId() + " has been allocated");
    }

    private int calculateEarning(char pickUpLocation, char dropLocation) {
        int distance = Math.abs(pickUpLocation - dropLocation) * 15;
        int earn = 100;
        distance -= 5;
        earn += distance * 10;
        return earn;
    }

    private Taxi getFreeTaxi(int pickUpTime,char pickUpLocation) {
        List<Taxi> freeTaxi = new ArrayList<>();
        for(Taxi t : taxies){
            if(t.isFree(pickUpTime,pickUpLocation)){
                freeTaxi.add(t);
            }
        }
        if(freeTaxi.isEmpty()){
            return null;
        }
        int minDistance = Integer.MAX_VALUE;
        for(Taxi t : freeTaxi){
            int travel = Math.abs(pickUpLocation - t.getCurrentSpot());
            minDistance = Math.min(minDistance,travel);
        }
        List<Taxi> taxiWithMinimum = new ArrayList<>();
        for(Taxi t: freeTaxi){
            int travel = Math.abs(pickUpLocation - t.getCurrentSpot());
            if(minDistance == travel){
                taxiWithMinimum.add(t);
            }
        }
        Taxi taxi = taxiWithMinimum.get(0);
        for(Taxi t: taxiWithMinimum){
            if(taxi.getEarn() > t.getEarn()){
                taxi = t;
            }
        }
        return taxi;
    }
    public void bookingStatus(){
        System.out.println("BookingID"+ "\t"+ "Earning"+"\t\t"+"DropTIME"+"\t"+"CustomerID"
        +"\t"+"CustomerPickUp"+"\t"+"CustomerDROP");
        for(Taxi t : taxies){
            for(Booking b: t.getBooking()){
                System.out.println("\t"+ b.getCurrentBookingBookingId()+"\t\t"+b.getEarn()+"\t\t\t\t"+b.getDropTime()+"\t\t\t\t" +
                        b.getCustomer().getCurrentCustomerCustomerID()+"\t\t\t"+b.getCustomer().getPickUpLocation()
                +"\t\t\t\t"+b.getCustomer().getDropLocation());
            }
        }
    }
}
