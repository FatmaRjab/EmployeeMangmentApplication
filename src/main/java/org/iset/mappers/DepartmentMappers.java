package org.iset.mappers;

import org.iset.dtos.DepartmentDTO;
import org.iset.dtos.EmployeeDTO;
import org.iset.entities.Department;
import org.iset.entities.Employee;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class DepartmentMappers {
    public Department fromDepartmentDtoToDepartment(DepartmentDTO departmentDTO) {
        Department department = new Department();
        BeanUtils.copyProperties(departmentDTO, department);
        return department;
    }

    public DepartmentDTO fromDepartmentToDepartmentDto(Department department) {
        DepartmentDTO departmentDTO = new DepartmentDTO();
        BeanUtils.copyProperties(department, departmentDTO);
        return departmentDTO;
    }
}
