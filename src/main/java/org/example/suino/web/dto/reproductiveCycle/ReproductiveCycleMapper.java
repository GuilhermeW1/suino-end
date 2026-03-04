package org.example.suino.web.dto.reproductiveCycle;

import org.example.suino.entity.ReproductiveCycle;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ReproductiveCycleMapper {
    ReproductiveCycleMapper INSTANCE = Mappers.getMapper(ReproductiveCycleMapper.class);


    ReproductiveCycle toReproductiveCycle(ReproductiveCycleCreateDTO cycle);

    @Mapping(source = "sow.id", target = "sowId")
    ReproductiveCycleResponseDTO toReproductiveCycleResponseDTO(ReproductiveCycle reproductiveCycle);

}
