package com.licence.project.mapper;

import com.licence.project.dto.UtilisateurDto;
import com.licence.project.models.Utilisateur;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface UtilisateurMapper extends EntityMapper<UtilisateurDto, Utilisateur> {

}
