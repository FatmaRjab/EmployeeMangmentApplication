package org.iset.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.iset.dtos.EmployeeDTO;
import org.iset.entities.Employee;
import org.iset.exceptions.EmployeeNotFoundException;
import org.iset.mappers.EmployeeMappers;
import org.iset.repositories.EmployeeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
@Slf4j
public class EmployeeService {
    private EmployeeRepository employeeRepository;
    private EmployeeMappers employeeMappers;

    public EmployeeDTO save(EmployeeDTO employeeDTO) {
        Employee employee = employeeMappers.fromEmployeeDtoToEmployee(employeeDTO);
        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMappers.fromEmployeeToEmployeeDto(savedEmployee);
    }

    public EmployeeDTO updateCustomer(EmployeeDTO employeeDTO) {
        Employee employee = employeeMappers.fromEmployeeDtoToEmployee(employeeDTO);
        Employee savedEmployee = employeeRepository.save(employee);
        return employeeMappers.fromEmployeeToEmployeeDto(savedEmployee);
    }

    public List<EmployeeDTO> listEmployee() {
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream()
                .map(employee -> employeeMappers.fromEmployeeToEmployeeDto(employee))
                .collect(Collectors.toList());
    }

    public void deleteEmployee(Long employeeId) {
        employeeRepository.deleteById(employeeId);
    }

    public List<EmployeeDTO> searchEmployees(String name) {
        List<Employee> employees = employeeRepository.searchEmployee(name);
        return employees.stream().map(cust -> employeeMappers.fromEmployeeToEmployeeDto(cust)).collect(Collectors.toList());

    }

    public List<EmployeeDTO> getEmployeeByDepartment(Long departmentId) {
        List<Employee> employees = employeeRepository.getEmployeeByDepartment(departmentId);
        return employees.stream().map(emp -> employeeMappers.fromEmployeeToEmployeeDto(emp)).collect(Collectors.toList());

    }

    public EmployeeDTO getEmployee(Long employeeId) throws EmployeeNotFoundException {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee Not found"));
        return employeeMappers.fromEmployeeToEmployeeDto(employee);

    }

    public List<EmployeeDTO> addEmployeeToMeeting(Long meetingId) {
        List<Employee> employees = employeeRepository.addEmployeeToMeeting(meetingId);
        return employees.stream().map(emp -> employeeMappers.fromEmployeeToEmployeeDto(emp)).collect(Collectors.toList());
    }
}
