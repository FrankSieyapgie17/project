package com.licence.project.mapper;

import com.licence.project.dto.UtilisateurDto;
import com.licence.project.models.Utilisateur;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UtilisateurMapper extends EntityMapper<UtilisateurDto, Utilisateur> {
}
