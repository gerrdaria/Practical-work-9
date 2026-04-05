public class CleaningService {

    public void scheduleCleaning(int roomNumber, String time) {
        System.out.println("Cleaning scheduled for room " + roomNumber + " at " + time);
    }

    public void performCleaning(int roomNumber) {
        System.out.println("Cleaning performed for room " + roomNumber);
    }
}