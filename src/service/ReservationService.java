package service;

import model.Customer;
import model.IRoom;
import model.Reservation;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// Handles rooms and reservations. Like CustomerService this is a
// singleton so the whole app works off one shared set of data.
public class ReservationService {

    private static ReservationService instance = null;

    // When no rooms are open we look this many days further out.
    public static final int RECOMMENDED_DAYS_ADDED = 7;

    // A HashMap keyed by room number guarantees room numbers stay unique.
    private final Map<String, IRoom> rooms = new HashMap<>();
    private final List<Reservation> reservations = new ArrayList<>();

    private ReservationService() {
    }

    public static ReservationService getInstance() {
        if (instance == null) {
            instance = new ReservationService();
        }
        return instance;
    }

    public void addRoom(IRoom room) {
        rooms.put(room.getRoomNumber(), room);
    }

    public IRoom getARoom(String roomId) {
        return rooms.get(roomId);
    }

    public Collection<IRoom> getAllRooms() {
        return rooms.values();
    }

    // Books a room but first walks through the existing reservations to
    // make sure the same room is not already taken for an overlapping range.
    public Reservation reserveARoom(Customer customer, IRoom room, Date checkInDate, Date checkOutDate) {
        for (Reservation reservation : reservations) {
            if (reservation.getRoom().equals(room)
                    && reservation.getCheckInDate().before(checkOutDate)
                    && reservation.getCheckOutDate().after(checkInDate)) {
                throw new IllegalArgumentException(
                        "Sorry, that room is already booked for the selected dates.");
            }
        }

        Reservation reservation = new Reservation(customer, room, checkInDate, checkOutDate);
        reservations.add(reservation);
        return reservation;
    }

    // Returns every room that is not booked during the requested dates.
    // Two ranges overlap when one starts before the other ends and ends
    // after the other starts.
    public Collection<IRoom> findRooms(Date checkInDate, Date checkOutDate) {
        List<IRoom> availableRooms = new ArrayList<>(rooms.values());

        for (Reservation reservation : reservations) {
            if (reservation.getCheckInDate().before(checkOutDate)
                    && reservation.getCheckOutDate().after(checkInDate)) {
                availableRooms.remove(reservation.getRoom());
            }
        }

        return availableRooms;
    }

    // Used when nothing is open for the requested dates. We push the dates
    // forward by a week and search again.
    public Collection<IRoom> findRecommendedRooms(Date checkInDate, Date checkOutDate) {
        Date newCheckIn = addDefaultPlusDays(checkInDate);
        Date newCheckOut = addDefaultPlusDays(checkOutDate);
        return findRooms(newCheckIn, newCheckOut);
    }

    public Date addDefaultPlusDays(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        calendar.add(Calendar.DATE, RECOMMENDED_DAYS_ADDED);
        return calendar.getTime();
    }

    public Collection<Reservation> getCustomersReservation(Customer customer) {
        List<Reservation> customerReservations = new ArrayList<>();
        for (Reservation reservation : reservations) {
            if (reservation.getCustomer().equals(customer)) {
                customerReservations.add(reservation);
            }
        }
        return customerReservations;
    }

    public void printAllReservation() {
        if (reservations.isEmpty()) {
            System.out.println("There are no reservations yet.");
            return;
        }

        for (Reservation reservation : reservations) {
            System.out.println(reservation);
            System.out.println();
        }
    }
}
