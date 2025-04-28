package com.licence.project.mapper;

import com.licence.project.dto.RolesDto;
import com.licence.project.models.Roles;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface RolesMapper extends EntityMapper<RolesDto, Roles> {
}
