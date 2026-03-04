package org.example.suino.web.dto.insemination;

import lombok.Data;

import java.time.LocalDate;

@Data
public class InseminationResponseDTO {
    private Long id;

    private LocalDate inseminationDate;

    private String tato;

    private Long cycleId;
}
