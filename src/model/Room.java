package model;

import java.util.Objects;

// A standard paid room. Implements IRoom so it can be used wherever a
// room is expected. The fields are final because once a room is created
// its number, price and type should not change.
public class Room implements IRoom {

    private final String roomNumber;
    private final Double price;
    private final RoomType enumeration;

    public Room(String roomNumber, Double price, RoomType enumeration) {
        this.roomNumber = roomNumber;
        this.price = price;
        this.enumeration = enumeration;
    }

    @Override
    public String getRoomNumber() {
        return roomNumber;
    }

    @Override
    public Double getRoomPrice() {
        return price;
    }

    @Override
    public RoomType getRoomType() {
        return enumeration;
    }

    // A room counts as free when it has no price or a price of zero.
    @Override
    public boolean isFree() {
        return price == null || price == 0.0;
    }

    @Override
    public String toString() {
        return "Room Number: " + roomNumber
                + " | Room Type: " + enumeration
                + " | Price: $" + price;
    }

    // Two rooms are considered the same when they share a room number.
    // This lets Collections like List.remove and contains work the way
    // we need when checking availability.
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IRoom)) {
            return false;
        }
        IRoom other = (IRoom) obj;
        return Objects.equals(roomNumber, other.getRoomNumber());
    }

    @Override
    public int hashCode() {
        return Objects.hash(roomNumber);
    }
}
