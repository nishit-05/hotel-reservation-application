package model;

// A room that costs nothing. It reuses everything from Room but forces
// the price to zero and prints "Free" instead of a dollar amount so the
// user can clearly tell paid and free rooms apart.
public class FreeRoom extends Room {

    public FreeRoom(String roomNumber, RoomType enumeration) {
        super(roomNumber, 0.0, enumeration);
    }

    @Override
    public String toString() {
        return "Room Number: " + getRoomNumber()
                + " | Room Type: " + getRoomType()
                + " | Price: Free";
    }
}
