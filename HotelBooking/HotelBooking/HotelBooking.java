package HotelBooking;

import java.util.*;

public class HotelBooking {
    private static final List<Hotel> bookings = new ArrayList<>();
    private static final int[] type1Rooms = {101, 102, 103, 104, 105};
    private static final int[] type2Rooms = {201, 202, 203, 204, 205};
    private static int idGenerator = 1;

    public static String bookRoom(int checkinTime, int checkoutTime, String roomType) {
        if (checkoutTime <= checkinTime) {
            return "Invalid time range. Check-out must be after check-in.";
        }
        if (!roomType.equals("Type-1") && !roomType.equals("Type-2")) {
            return "Invalid room type. Choose Type-1 or Type-2.";
        }

        int roomNo = findAvailableRoom(roomType);
        if (roomNo == 0) {
            return "No rooms available for " + roomType + ".";
        }

        int price = Hotel.calculatePrice(roomType, checkinTime, checkoutTime);
        Hotel booking = new Hotel(idGenerator++, roomNo, checkinTime, checkoutTime, roomType, price);
        bookings.add(booking);
        return String.format("Room booked successfully! %s", booking.toString());
    }

    private static int findAvailableRoom(String roomType) {
        int[] rooms = roomType.equals("Type-1") ? type1Rooms : type2Rooms;
        Set<Integer> occupied = new HashSet<>();
        for (Hotel booking : bookings) {
            if (booking.getRoomType().equals(roomType)) {
                occupied.add(booking.getRoomNo());
            }
        }
        for (int room : rooms) {
            if (!occupied.contains(room)) {
                return room;
            }
        }
        return 0;
    }

    public static String cancelBooking(int bookingId) {
        Iterator<Hotel> iterator = bookings.iterator();
        while (iterator.hasNext()) {
            Hotel booking = iterator.next();
            if (booking.getBookingId() == bookingId) {
                iterator.remove();
                return String.format("Booking %d canceled. Room %d is now available.", bookingId, booking.getRoomNo());
            }
        }
        return String.format("Booking ID %d not found.", bookingId);
    }

    public static String listBookings() {
        if (bookings.isEmpty()) {
            return "No active bookings.";
        }
        StringBuilder builder = new StringBuilder("Active bookings:\n");
        for (Hotel booking : bookings) {
            builder.append(booking).append("\n");
        }
        return builder.toString();
    }

    public static String listAvailability() {
        return String.format("Available rooms - Type-1: %d, Type-2: %d", countAvailable("Type-1"), countAvailable("Type-2"));
    }

    private static int countAvailable(String roomType) {
        int capacity = roomType.equals("Type-1") ? type1Rooms.length : type2Rooms.length;
        int occupied = 0;
        for (Hotel booking : bookings) {
            if (booking.getRoomType().equals(roomType)) {
                occupied++;
            }
        }
        return capacity - occupied;
    }
}
