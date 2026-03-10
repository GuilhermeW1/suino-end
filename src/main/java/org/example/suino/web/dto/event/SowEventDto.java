package org.example.suino.web.dto.event;

import java.time.LocalDateTime;
import java.util.Map;

public record SowEventDto (
        Long id,
        String description,
        LocalDateTime createdAt,
        Map<String, Object> details
        
){}
