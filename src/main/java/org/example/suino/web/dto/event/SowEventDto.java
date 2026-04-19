package org.example.suino.web.dto.event;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

public record SowEventDto (
        Long id,
        String description,
        LocalDate eventDate,
        LocalDateTime createdAt,
        String type,
        Map<String, Object> details
){}
