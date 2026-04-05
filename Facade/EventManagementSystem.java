public class EventManagementSystem {

    public void bookConferenceHall(String hallName) {
        System.out.println("Conference hall booked: " + hallName);
    }

    public void orderEquipment(String equipment) {
        System.out.println("Equipment ordered: " + equipment);
    }

    public void cancelEvent(String hallName) {
        System.out.println("Event in hall " + hallName + " cancelled");
    }
}