package org.example.suino.web.dto.reproductiveCycle;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReproductiveCycleUpdateDTO {
    private Long id;

    private LocalDateTime startDate;

    private Long sowId;

    private LocalDateTime endDate;
}
