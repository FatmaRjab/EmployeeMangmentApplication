package org.iset.services;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.iset.dtos.DepartmentDTO;
import org.iset.dtos.EmployeeDTO;
import org.iset.entities.Department;
import org.iset.entities.Employee;
import org.iset.exceptions.DepartmentNotFoundException;
import org.iset.exceptions.EmployeeNotFoundException;
import org.iset.mappers.DepartmentMappers;
import org.iset.mappers.EmployeeMappers;
import org.iset.repositories.DepartmentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@AllArgsConstructor
@Slf4j
public class DepartmentService {
    private DepartmentMappers departmentMappers;
    private DepartmentRepository departmentRepository;
    public DepartmentDTO save(DepartmentDTO departmentDTO) {
        Department department = departmentMappers.fromDepartmentDtoToDepartment(departmentDTO);
        Department savedDepartment = departmentRepository.save(department);
        return departmentMappers.fromDepartmentToDepartmentDto(savedDepartment);
    }

    public List<DepartmentDTO> listDepartment() {
        List<Department> departments = departmentRepository.findAll();
        return departments.stream()
                .map(department -> departmentMappers.fromDepartmentToDepartmentDto(department))
                .collect(Collectors.toList());

    }

    public List<DepartmentDTO> searchDepartment(String name) {
        List<Department> departments = departmentRepository.searchDepartment(name);
        return departments.stream().map(cust -> departmentMappers.fromDepartmentToDepartmentDto(cust)).collect(Collectors.toList());

    }

    public void deleteDepartment(Long departmentId) {
        departmentRepository.deleteById(departmentId);
    }

    public DepartmentDTO getDepartment(Long departmentId) throws DepartmentNotFoundException{
        Department department = departmentRepository.findById(departmentId)
                .orElseThrow(() -> new DepartmentNotFoundException("Department Not found"));
        return departmentMappers.fromDepartmentToDepartmentDto(department);
    }
}
