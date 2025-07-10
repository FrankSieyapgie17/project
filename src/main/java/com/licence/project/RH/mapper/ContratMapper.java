package com.licence.project.RH.mapper;

import com.licence.project.RH.dto.ContratDto;
import com.licence.project.RH.models.Contrat;
import com.licence.project.mapper.EntityMapper;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ContratMapper extends EntityMapper<ContratDto, Contrat> {
}
