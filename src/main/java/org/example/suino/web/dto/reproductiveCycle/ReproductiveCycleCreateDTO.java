package org.example.suino.web.dto.reproductiveCycle;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ReproductiveCycleCreateDTO {
    private LocalDateTime startDate;

    private Long sowId;
}
