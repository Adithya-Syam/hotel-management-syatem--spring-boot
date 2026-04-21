package HotelManagementSystem;

import org.springframework.stereotype.Service;

import java.util.ArrayList;

@Service
public class DataService {

    private final ArrayList<Room> rooms = new ArrayList<>();
    private final ArrayList<Guest> guests = new ArrayList<>();
    private final ArrayList<Employee> employees = new ArrayList<>();
    private final ArrayList<Reservation> reservations = new ArrayList<>();

    public ArrayList<Room> getRooms() {
        return rooms;
    }

    public ArrayList<Guest> getGuests() {
        return guests;
    }

    public ArrayList<Employee> getEmployees() {
        return employees;
    }

    public ArrayList<Reservation> getReservations() {
        return reservations;
    }
}
