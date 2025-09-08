package org.iset.dtos;

import lombok.Data;

import java.util.Date;
@Data

public class MeetingDTO {
    private Long id;
    private String name;
    private Date date;
    private Long salle;
    private String subject;
}
