package com.licence.project.mapper;

import com.licence.project.dto.VenteDto;
import com.licence.project.models.Vente;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface VenteMapper extends EntityMapper<VenteDto, Vente> {
}
