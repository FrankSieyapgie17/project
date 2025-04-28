package com.licence.project.mapper;

import com.licence.project.dto.ClientDto;
import com.licence.project.models.Client;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ClientMapper extends EntityMapper<ClientDto, Client>{
}
