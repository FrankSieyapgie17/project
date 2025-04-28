package com.licence.project.mapper;

import com.licence.project.dto.FournisseurDto;
import com.licence.project.models.Fournisseur;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface FournisseurMapper extends EntityMapper<FournisseurDto, Fournisseur> {
}
