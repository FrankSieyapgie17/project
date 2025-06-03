package com.licence.project.mapper;

import com.licence.project.dto.LigneVenteDto;
import com.licence.project.models.LigneVente;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LigneVenteMapper extends EntityMapper<LigneVenteDto, LigneVente> {
}
