package com.licence.project.mapper;

import com.licence.project.dto.MarqueDto;
import com.licence.project.models.Marque;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MarqueMapper extends EntityMapper<MarqueDto, Marque> {
}
