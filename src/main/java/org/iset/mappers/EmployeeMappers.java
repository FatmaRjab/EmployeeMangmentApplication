package org.iset.mappers;

import org.iset.dtos.DepartmentDTO;
import org.iset.dtos.EmployeeDTO;
import org.iset.dtos.MeetingDTO;
import org.iset.entities.Department;
import org.iset.entities.Employee;
import org.iset.entities.Meeting;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

@Service
public class EmployeeMappers {

    public Employee fromEmployeeDtoToEmployee(EmployeeDTO employeeDTO) {
        Employee employee = new Employee();
        BeanUtils.copyProperties(employeeDTO, employee);
        if(employeeDTO.getDepartment() != null) {
            employee.setDepartment(fromDepartmentDtoToDepartment(employeeDTO.getDepartment()));
        }
        if( employeeDTO.getMeeting() != null) {
            employee.setMeeting(fromMeetingDtoToMeeting(employeeDTO.getMeeting()));
        }
        return employee;
    }

    public EmployeeDTO fromEmployeeToEmployeeDto(Employee employee) {
        EmployeeDTO employeeDTO = new EmployeeDTO();
        BeanUtils.copyProperties(employee, employeeDTO);
        if(employee.getDepartment() != null){
            employeeDTO.setDepartment(fromDepartmentToDepartmentDto(employee.getDepartment()));
        }
        if(employee.getMeeting() != null){
            employeeDTO.setMeeting(fromMeetingToMeetingDto(employee.getMeeting()));
        }
        return employeeDTO;
    }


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
    public Meeting fromMeetingDtoToMeeting(MeetingDTO meetingDTO) {
        Meeting meeting = new Meeting();
        BeanUtils.copyProperties(meetingDTO, meeting);
        return meeting;
    }

    public  MeetingDTO fromMeetingToMeetingDto(Meeting meeting) {
        MeetingDTO meetingDTO = new MeetingDTO();
        BeanUtils.copyProperties(meeting, meetingDTO);
        return meetingDTO;
    }


}
