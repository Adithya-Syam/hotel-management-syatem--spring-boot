package HotelManagementSystem;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeApiController {

    @Autowired
    private DataService dataService;

    @GetMapping
    public List<Employee> getAllEmployees() {
        return dataService.getEmployees();
    }

    @PostMapping
    public Employee addEmployee(@RequestBody Employee employee) {
        int id = dataService.getEmployees().size();
        employee.setId(id);
        dataService.getEmployees().add(employee);
        return employee;
    }

    @GetMapping("/{id}")
    public Employee getEmployee(@PathVariable int id) {
        if (id >= 0 && id < dataService.getEmployees().size()) {
            return dataService.getEmployees().get(id);
        }
        return null;
    }

    @PutMapping("/{id}")
    public Employee updateEmployee(@PathVariable int id, @RequestBody Employee employee) {
        if (id >= 0 && id < dataService.getEmployees().size()) {
            employee.setId(id);
            dataService.getEmployees().set(id, employee);
            return employee;
        }
        return null;
    }
}
