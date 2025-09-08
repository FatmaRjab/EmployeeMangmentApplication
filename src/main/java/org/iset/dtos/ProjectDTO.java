package org.iset.dtos;

import lombok.Data;

import java.util.Date;

@Data

public class ProjectDTO {
    private Long id;
    private String name;
    private Date dateStart;
    private Date dateEnd;
    private Long numberEmp;
}
