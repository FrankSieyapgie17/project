package com.licence.project.mapper;

import com.licence.project.dto.ProduitRecuDto;
import com.licence.project.models.ProduitsRecu;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")
public interface ProduitRecuMapper extends EntityMapper<ProduitRecuDto, ProduitsRecu> {
}
