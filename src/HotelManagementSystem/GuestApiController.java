package HotelManagementSystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guests")
public class GuestApiController {

    @Autowired
    private DataService dataService;

    @GetMapping
    public List<Guest> getAllGuests() {
        return dataService.getGuests();
    }

    @PostMapping
    public Guest addGuest(@RequestBody Guest guest) {
        int id = dataService.getGuests().size();
        guest.setId(id);
        dataService.getGuests().add(guest);
        return guest;
    }

    @GetMapping("/{id}")
    public Guest getGuest(@PathVariable int id) {
        if (id >= 0 && id < dataService.getGuests().size()) {
            return dataService.getGuests().get(id);
        }
        return null;
    }

    @PutMapping("/{id}")
    public Guest updateGuest(@PathVariable int id, @RequestBody Guest guest) {
        if (id >= 0 && id < dataService.getGuests().size()) {
            guest.setId(id);
            dataService.getGuests().set(id, guest);
            return guest;
        }
        return null;
    }
}
