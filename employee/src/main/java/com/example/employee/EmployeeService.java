package com.example.employee;

import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public EmployeeDTO saveEmployee(EmployeeDTO dto) {
    Employee e = new Employee(dto.getId(), dto.getName(), dto.getSalary());
    Employee saved = repo.save(e);
    return new EmployeeDTO(saved.getId(), saved.getName(), saved.getSalary());
}

    public List<EmployeeDTO> getAllEmployees() {
    return repo.findAll()
        .stream()
        .map(e -> new EmployeeDTO(e.getId(), e.getName(), e.getSalary()))
        .toList();
}
    public void deleteEmployee(int id){
    Optional<Employee> emp = repo.findById(id);

    if(emp.isPresent()){
        repo.deleteById(id);
    } else {
       // throw new RuntimeException("Employee not found");
       throw new ResourceNotFoundException("Employee not found with id: " + id);
    }
}
}
