package com.licence.project.mapper;

import com.licence.project.dto.LigneVenteDto;
import com.licence.project.models.LigneVente;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface LigneVenteMapper extends EntityMapper<LigneVenteDto, LigneVente> {
    @Mapping(source = "produits", target = "produitsDto")
    LigneVenteDto toDto(LigneVente ligneVente);

    @Mapping(source = "produitsDto", target = "produits")
    LigneVente toEntity(LigneVenteDto ligneVenteDto);
}
