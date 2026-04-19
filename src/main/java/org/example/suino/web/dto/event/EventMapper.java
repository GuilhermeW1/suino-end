package org.example.suino.web.dto.event;

import org.example.suino.entity.SowEvent;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {VaccineMapper.class} )
public interface EventMapper {
    SowEventDto toSowEventDto(SowEvent event);
}
