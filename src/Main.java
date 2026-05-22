public class Main{
    public static void main(String[] args) {
        int num = 4;
        BookingSystem booking = new BookingSystem(num);
        Customer c1 = new Customer('A','B',9);
        Customer c2 = new Customer('B','D',8);
        Customer c3 = new Customer('D','A',10);
        Customer c4 = new Customer('A','C',10);

        booking.bookTaxi(c1);
        booking.bookTaxi(c2);
        booking.bookTaxi(c3);
        booking.bookTaxi(c4);
        booking.bookingStatus();
    }
}