package org.example.suino.web.dto.reproductiveCycle;

import lombok.Data;
import org.mapstruct.Mapping;

import java.time.LocalDateTime;

@Data
public class ReproductiveCycleResponseDTO {
    private LocalDateTime startDate;

    private Long sowId;
}
