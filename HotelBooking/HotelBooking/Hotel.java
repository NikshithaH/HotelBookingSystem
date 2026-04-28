package HotelBooking;

public class Hotel {
    private final int bookingId;
    private final int roomNo;
    private final int checkinTime;
    private final int checkoutTime;
    private final String roomType;
    private final int price;

    public Hotel(int bookingId, int roomNo, int checkinTime, int checkoutTime, String roomType, int price) {
        this.bookingId = bookingId;
        this.roomNo = roomNo;
        this.checkinTime = checkinTime;
        this.checkoutTime = checkoutTime;
        this.roomType = roomType;
        this.price = price;
    }

    public static int calculatePrice(String roomType, int checkinTime, int checkoutTime) {
        int duration = checkoutTime - checkinTime;
        if (duration <= 0) {
            return 0;
        }
        int rate = roomType.equals("Type-1") ? 1000 : 2000;
        return duration * rate;
    }

    public int getBookingId() {
        return bookingId;
    }

    public int getRoomNo() {
        return roomNo;
    }

    public int getCheckinTime() {
        return checkinTime;
    }

    public int getCheckoutTime() {
        return checkoutTime;
    }

    public String getRoomType() {
        return roomType;
    }

    public int getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return String.format("Booking ID: %d | Room No: %d | Type: %s | Check-in: %d | Check-out: %d | Price: Rs.%d",
                bookingId, roomNo, roomType, checkinTime, checkoutTime, price);
    }
}
