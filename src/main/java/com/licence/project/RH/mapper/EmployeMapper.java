package com.licence.project.RH.mapper;

import com.licence.project.RH.dto.EmployeDto;
import com.licence.project.RH.models.Employe;
import com.licence.project.mapper.EntityMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EmployeMapper extends EntityMapper<EmployeDto, Employe> {
}
