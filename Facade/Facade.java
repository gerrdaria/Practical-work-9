public class Facade {
    public static void main(String[] args) {
        RoomBookingSystem roomBookingSystem = new RoomBookingSystem();
        RestaurantSystem restaurantSystem = new RestaurantSystem();
        EventManagementSystem eventManagementSystem = new EventManagementSystem();
        CleaningService cleaningService = new CleaningService();
        TaxiService taxiService = new TaxiService();

        HotelFacade hotelFacade = new HotelFacade(
                roomBookingSystem,
                restaurantSystem,
                eventManagementSystem,
                cleaningService,
                taxiService
        );

        hotelFacade.bookRoomWithServices(101, "Daria", "Pasta and tea", "18:00");
        System.out.println();

        hotelFacade.organizeEvent("Conference Hall A", "Projector and microphones", 205, "Guest Speaker");
        System.out.println();

        hotelFacade.reserveRestaurantTableWithTaxi("Anna", 7, "Airport");
        System.out.println();

        hotelFacade.cancelRoomBooking(101);
        System.out.println();

        hotelFacade.cancelEvent("Conference Hall A");
        System.out.println();

        hotelFacade.cancelRestaurantReservation(7);
        System.out.println();

        hotelFacade.requestCleaningNow(205);
    }
}