package org.example.suino.web.dto.insemination;

import lombok.Data;

import java.time.LocalDate;

@Data
public class InseminationCreateDTO {
    private LocalDate inseminationDate;

    private String tato;

    private Long cycleId;
}
