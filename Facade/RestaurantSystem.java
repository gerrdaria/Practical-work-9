public class RestaurantSystem {

    public void reserveTable(String guestName, int tableNumber) {
        System.out.println("Table " + tableNumber + " reserved for " + guestName);
    }

    public void orderFood(String guestName, String food) {
        System.out.println("Food order for " + guestName + ": " + food);
    }

    public void cancelTableReservation(int tableNumber) {
        System.out.println("Table reservation " + tableNumber + " cancelled");
    }
}