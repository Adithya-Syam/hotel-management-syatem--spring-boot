package HotelManagementSystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rooms")
public class RoomApiController {

    @Autowired
    private DataService dataService;

    @GetMapping
    public List<Room> getAllRooms() {
        return dataService.getRooms();
    }

    @PostMapping
    public Room addRoom(@RequestBody Room room) {
        int id = dataService.getRooms().size();
        room.setId(id);
        dataService.getRooms().add(room);
        return room;
    }

    @GetMapping("/{id}")
    public Room getRoom(@PathVariable int id) {
        if (id >= 0 && id < dataService.getRooms().size()) {
            return dataService.getRooms().get(id);
        }
        return null;
    }

    @PutMapping("/{id}")
    public Room updateRoom(@PathVariable int id, @RequestBody Room room) {
        if (id >= 0 && id < dataService.getRooms().size()) {
            room.setId(id);
            dataService.getRooms().set(id, room);
            return room;
        }
        return null;
    }
}
