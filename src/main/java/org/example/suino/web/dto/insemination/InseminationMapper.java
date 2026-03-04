package org.example.suino.web.dto.insemination;

import org.example.suino.entity.Insemination;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface InseminationMapper {
    InseminationMapper INSTANCE = Mappers.getMapper(InseminationMapper.class);

    @Mapping(source = "cycleId", target = "cycle.id")
    Insemination toInsemination(InseminationCreateDTO inseminationCreateDTO);

    @Mapping(source = "cycle.id", target = "cycleId")
    InseminationResponseDTO toInseminationResponseDTO(Insemination insemination);
}
