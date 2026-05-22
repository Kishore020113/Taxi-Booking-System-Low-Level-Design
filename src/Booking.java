public class Booking {
    private static int bookingId = 1;
    private int earn;
    private int dropTime;
    private Customer customer;
    private int currentBooking;

    public Booking(int earn, int dropTime, Customer customer){
        this.earn = earn;
        this.dropTime = dropTime;
        this.customer = customer;
        this.currentBooking = bookingId++;
    }

    public int getCurrentBookingBookingId() {
        return currentBooking;
    }

    public int getEarn() {
        return earn;
    }

    public int getDropTime() {
        return dropTime;
    }

    public Customer getCustomer() {
        return customer;
    }
}
