package model;

// Common contract for every room in the hotel. Both paid rooms (Room)
// and free rooms (FreeRoom) follow this interface so the rest of the
// application can treat them the same way.
public interface IRoom {

    public String getRoomNumber();

    public Double getRoomPrice();

    public RoomType getRoomType();

    public boolean isFree();
}
