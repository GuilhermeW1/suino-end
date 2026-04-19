package org.example.suino.web.dto.sow;
import java.time.LocalDate;

public record SowCreateDTO (
     String earTag,
     Integer titsNumber,
     LocalDate arrivalDate
){}
