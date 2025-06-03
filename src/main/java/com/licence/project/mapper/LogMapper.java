package com.licence.project.mapper;

import com.licence.project.dto.LogDto;
import com.licence.project.models.Log;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LogMapper extends EntityMapper<LogDto, Log> {
}
