public class HotelFacade {
    private RoomBookingSystem roomBookingSystem;
    private RestaurantSystem restaurantSystem;
    private EventManagementSystem eventManagementSystem;
    private CleaningService cleaningService;
    private TaxiService taxiService;

    public HotelFacade(RoomBookingSystem roomBookingSystem,
                       RestaurantSystem restaurantSystem,
                       EventManagementSystem eventManagementSystem,
                       CleaningService cleaningService,
                       TaxiService taxiService) {
        this.roomBookingSystem = roomBookingSystem;
        this.restaurantSystem = restaurantSystem;
        this.eventManagementSystem = eventManagementSystem;
        this.cleaningService = cleaningService;
        this.taxiService = taxiService;
    }

    public void bookRoomWithServices(int roomNumber, String guestName, String food, String cleaningTime) {
        System.out.println(" Booking room with services ");

        if (roomBookingSystem.checkAvailability(roomNumber)) {
            roomBookingSystem.bookRoom(roomNumber, guestName);
            restaurantSystem.orderFood(guestName, food);
            cleaningService.scheduleCleaning(roomNumber, cleaningTime);
        } else {
            System.out.println("Room is not available");
        }
    }

    public void organizeEvent(String hallName, String equipment, int roomNumber, String guestName) {
        System.out.println(" Organizing event ");

        eventManagementSystem.bookConferenceHall(hallName);
        eventManagementSystem.orderEquipment(equipment);

        if (roomBookingSystem.checkAvailability(roomNumber)) {
            roomBookingSystem.bookRoom(roomNumber, guestName);
        } else {
            System.out.println("Participant room is not available");
        }
    }

    public void reserveRestaurantTableWithTaxi(String guestName, int tableNumber, String destination) {
        System.out.println(" Reserving restaurant table with taxi ");

        restaurantSystem.reserveTable(guestName, tableNumber);
        taxiService.bookTaxi(guestName, destination);
    }

    public void cancelRoomBooking(int roomNumber) {
        System.out.println(" Cancelling room booking ");
        roomBookingSystem.cancelBooking(roomNumber);
    }

    public void cancelEvent(String hallName) {
        System.out.println(" Cancelling event ");
        eventManagementSystem.cancelEvent(hallName);
    }

    public void cancelRestaurantReservation(int tableNumber) {
        System.out.println(" Cancelling restaurant reservation ");
        restaurantSystem.cancelTableReservation(tableNumber);
    }

    public void requestCleaningNow(int roomNumber) {
        System.out.println(" Request cleaning now ");
        cleaningService.performCleaning(roomNumber);
    }
}