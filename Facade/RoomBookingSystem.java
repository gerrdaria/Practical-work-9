public class RoomBookingSystem {

    public boolean checkAvailability(int roomNumber) {
        System.out.println("Checking availability for room: " + roomNumber);
        return true;
    }

    public void bookRoom(int roomNumber, String guestName) {
        System.out.println("Room " + roomNumber + " booked for " + guestName);
    }

    public void cancelBooking(int roomNumber) {
        System.out.println("Booking for room " + roomNumber + " cancelled");
    }
}