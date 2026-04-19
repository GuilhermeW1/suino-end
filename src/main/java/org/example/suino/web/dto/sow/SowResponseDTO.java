package org.example.suino.web.dto.sow;

import lombok.*;

import java.time.LocalDate;

public record SowResponseDTO (
     Long id,
     String earTag,
     Integer titsNumber,
     LocalDate arrivalDate,
     Boolean deleted
){}
