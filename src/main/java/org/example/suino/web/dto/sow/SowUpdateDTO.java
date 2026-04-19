package org.example.suino.web.dto.sow;


import java.time.LocalDate;

public record SowUpdateDTO (
     Long id,
     Integer titsNumber,
     LocalDate arrivalDate
){}
