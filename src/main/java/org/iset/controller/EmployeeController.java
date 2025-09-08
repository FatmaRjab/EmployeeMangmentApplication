package org.iset.controller;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.iset.dtos.EmployeeDTO;
import org.iset.exceptions.EmployeeNotFoundException;
import org.iset.services.EmployeeService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@Slf4j
@CrossOrigin("*")
public class EmployeeController {
    private EmployeeService employeeService;

    @PostMapping("/employee")
    public EmployeeDTO saveEmployee(@RequestBody EmployeeDTO employeeDTO) {

        return employeeService.save(employeeDTO);
    }

    @PutMapping("/employee/{employeeId}")
    public EmployeeDTO updateCustomer(@PathVariable Long employeeId, @RequestBody EmployeeDTO employeeDTO) {
        employeeDTO.setId(employeeId);
        return employeeService.save(employeeDTO);
    }

    @GetMapping("/employeesList")
    public List<EmployeeDTO> getEmployee() {
        return employeeService.listEmployee();

    }

    @GetMapping("/employee/search")
    public List<EmployeeDTO> searchEmployees(@RequestParam(name = "name", defaultValue = "") String name) {
        return employeeService.searchEmployees("%" + name + "%");
    }

    @GetMapping("/byDepartmentId/{id}")
    public List<EmployeeDTO> getEmployeeByDepartment(@PathVariable(name = "id") Long departmentId) {
        return employeeService.getEmployeeByDepartment( departmentId);
    }



    @GetMapping("/employee/{id}")
    public EmployeeDTO getEmployee(@PathVariable(name = "id") Long employeeId) throws EmployeeNotFoundException {
        return employeeService.getEmployee(employeeId);
    }

    @DeleteMapping("/employee/{id}")
    public void deleteEmployee(@PathVariable Long id) {

        employeeService.deleteEmployee(id);
    }


}
