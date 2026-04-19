package org.example.suino.web.dto.event;
import java.time.LocalDate;

public record VaccineCreateDTO (
    String vaccineName,
    String description,
    LocalDate eventDate
){}
