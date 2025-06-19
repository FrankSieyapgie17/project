package com.licence.project.mapper;

import com.licence.project.dto.ProduitsDto;
import com.licence.project.models.Produits;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {CategorieMapper.class})
public interface ProduitsMapper extends EntityMapper<ProduitsDto, Produits> {

    @Mapping(source = "categorie", target = "categorieDto")
    ProduitsDto toDto(Produits produit);

    @InheritInverseConfiguration
    Produits toEntity(ProduitsDto dto);
}
