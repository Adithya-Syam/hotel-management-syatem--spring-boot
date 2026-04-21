package HotelManagementSystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reservations")
public class ReservationApiController {

    @Autowired
    private DataService dataService;

    @GetMapping
    public List<Reservation> getAllReservations() {
        return dataService.getReservations();
    }

    @PostMapping
    public Reservation addReservation(@RequestBody Reservation reservation) {
        dataService.getReservations().add(reservation);
        return reservation;
    }

    @GetMapping("/{id}")
    public Reservation getReservation(@PathVariable int id) {
        if (id >= 0 && id < dataService.getReservations().size()) {
            return dataService.getReservations().get(id);
        }
        return null;
    }

    @PutMapping("/{id}")
    public Reservation updateReservation(@PathVariable int id, @RequestBody Reservation reservation) {
        if (id >= 0 && id < dataService.getReservations().size()) {
            dataService.getReservations().set(id, reservation);
            return reservation;
        }
        return null;
    }
}
