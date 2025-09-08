package org.iset.entities;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

    @ManyToOne
    private Project project;
    @ManyToOne
    private Department department;
    @ManyToOne
    private Meeting meeting;
}
