package com.licence.project.mapper;

import com.licence.project.dto.ReceptionDto;
import com.licence.project.models.Reception;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ReceptionMapper extends EntityMapper<ReceptionDto, Reception> {
}
