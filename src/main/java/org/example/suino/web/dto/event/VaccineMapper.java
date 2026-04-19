package org.example.suino.web.dto.event;

import org.example.suino.entity.SowEvent;
import org.example.suino.entity.Vaccine;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VaccineMapper {
    SowEventDto toSowEventDto(Vaccine vaccine);

}
