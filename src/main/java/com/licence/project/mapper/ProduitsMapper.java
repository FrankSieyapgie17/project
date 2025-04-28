package com.licence.project.mapper;

import com.licence.project.dto.ProduitsDto;
import com.licence.project.models.Produits;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProduitsMapper extends EntityMapper<ProduitsDto, Produits> {
}
