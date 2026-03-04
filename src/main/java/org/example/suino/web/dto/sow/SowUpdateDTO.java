package org.example.suino.web.dto.sow;

import lombok.Data;

import java.time.LocalDate;

@Data
public class SowUpdateDTO {
    private Long id;

    private Integer titsNumber;

    private LocalDate arrivalDate;
}
