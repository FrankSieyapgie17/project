package com.licence.project.mapper;

import com.licence.project.dto.CategorieDto;
import com.licence.project.models.Categorie;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategorieMapper extends EntityMapper<CategorieDto, Categorie> {
}
