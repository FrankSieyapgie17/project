package com.licence.project.mapper;

import com.licence.project.dto.VenteDto;
import com.licence.project.models.Vente;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {LigneVenteMapper.class, ClientMapper.class})
public interface VenteMapper extends EntityMapper<VenteDto, Vente> {

    // @Mapping(source = "client", target = "clientDto")
   // @Mapping(source = "ligneVentes", target = "ligneVentes", ignore = true)
    VenteDto toDto(Vente vente);

   // @Mapping(source = "ligneVentes", target = "ligneVentes", ignore = true)
    Vente toEntity(VenteDto dto);

    //@Mapping(source = "client", target = "clientDto")
    List<VenteDto> toDto(List<Vente> ventes);

}


