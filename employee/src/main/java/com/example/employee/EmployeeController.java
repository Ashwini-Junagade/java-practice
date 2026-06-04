package com.example.employee;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

   @PostMapping("/employees")
public EmployeeDTO addEmployee(@RequestBody @Valid EmployeeDTO dto) {
    return service.saveEmployee(dto);
}

@GetMapping("/employees")
public List<EmployeeDTO> getEmployees() {
    return service.getAllEmployees();
}
   @PutMapping("/employees/{id}")
public EmployeeDTO updateEmployee(@PathVariable int id, @RequestBody EmployeeDTO dto){
    dto.setId(id);
    return service.saveEmployee(dto);
}
@DeleteMapping("/employees/{id}")
public String deleteEmployee(@PathVariable int id){
    service.deleteEmployee(id);
    return "Deleted";
}
}