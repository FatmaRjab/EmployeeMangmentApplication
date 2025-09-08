package org.iset.dtos;

import lombok.Data;
import org.iset.entities.Department;

import java.util.Date;

@Data
public class EmployeeDTO {
    private Long id;
    private Long cin;
    private String name;
    private Number phone;
    private String email;
    private String gender;
    private String role;
    private Date birthDate;
    private String address;
    private Date startDate;
    private Float salary;
    private DepartmentDTO department;
    private MeetingDTO meeting;

}
