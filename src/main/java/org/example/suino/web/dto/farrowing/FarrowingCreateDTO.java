package org.example.suino.web.dto.farrowing;

import lombok.Data;
import org.example.suino.entity.ReproductiveCycle;

import java.time.LocalDate;

@Data
public class FarrowingCreateDTO {
    private Integer bornAlive;

    private Integer bornDeath;

    private LocalDate bornDate;

    private Integer totalBorn;

    private Long cycleId;
}
