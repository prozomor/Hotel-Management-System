package hotelmanagementsystem;

public class Room {
    private int roomNumber;
    private String roomType;
    private double price;
    private boolean isOccupied;
    private Guest currentGuest;

    public Room(int roomNumber, String roomType, double price) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
        this.isOccupied = false;
    }

    public int getRoomNumber() { return roomNumber; }
    public boolean isOccupied() { return isOccupied; }
    public Guest getCurrentGuest() { return currentGuest; } // مهمة لطباعة بيانات المغادر

    public void checkIn(Guest guest) {
        this.currentGuest = guest;
        this.isOccupied = true;
    }

    public void checkOut() {
        this.currentGuest = null;
        this.isOccupied = false;
    }

    @Override
    public String toString() {
        return "Room " + roomNumber + " [" + roomType + "] - $" + price + " - " + (isOccupied ? "Occupied" : "Available");
    }
}