public class Customer {
    private static int customerID = 1;
    private char pickUpLocation;
    private char dropLocation;
    private int pickUpTime;
    private int currentCustomer;

    public Customer(char pickUpLocation,char dropLocation,int pickUpTime) {
        this.pickUpLocation = pickUpLocation;
        this.dropLocation = dropLocation;
        this.pickUpTime = pickUpTime;
        this.currentCustomer = customerID++;
    }
    public char getDropLocation() {
        return dropLocation;
    }

    public char getPickUpLocation() {
        return pickUpLocation;
    }

    public int getPickUpTime() {
        return pickUpTime;
    }

    public int getCurrentCustomerCustomerID() {
        return currentCustomer;
    }
}
