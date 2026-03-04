package org.example.suino.web.dto.sow;

import org.example.suino.entity.Sow;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface SowMapper {
    SowMapper INSTANCE = Mappers.getMapper(SowMapper.class);

    SowCreateDTO toSowCreateDto(Sow sow);
    Sow toSow(SowCreateDTO sowCreateDto);

    SowUpdateDTO toSowUpdateDto(Sow sow);
    Sow toSow(SowUpdateDTO sowUpdateDto);

    SowResponseDTO toSowResponseDto(Sow sow);
}
