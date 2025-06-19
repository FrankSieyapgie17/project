package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.dto.RolesDto;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.UtilisateurRoleDto;
import com.licence.project.mapper.RolesMapper;
import com.licence.project.mapper.UtilisateurMapper;
import com.licence.project.models.Roles;
import com.licence.project.models.Utilisateur;
import com.licence.project.repository.RolesRepository;
import com.licence.project.repository.UtilisateurRepository;
import com.licence.project.service.RolesServcie;
import com.licence.project.service.UtilisateurRoleService;
import com.licence.project.service.UtilisateurService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;


@Slf4j
@Service
@RequiredArgsConstructor
@Transactional
public class UtilisateurRoleServiceImpl implements UtilisateurRoleService {
    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurService utilisateurService;
    private final UtilisateurMapper utilisateurMapper;
    private final RolesServcie rolesServcie;
    private final RolesMapper rolesMapper;
    private final RolesRepository rolesRepository;

    @Override
    public String addRolesUser(UtilisateurRoleDto utilisateurRoleDto) {
        Optional<Utilisateur> optionalUser = utilisateurRepository.findById(utilisateurRoleDto.getUtilisateurDto().getId());

        if (optionalUser.isEmpty()) {
            throw new EntityNotFoundException("Utilisateur introuvable", ErrorCodes.UTILISATEUR_NOT_FOUND);
        }

        UtilisateurDto utilisateurDto = utilisateurMapper.toDto(optionalUser.get());

        // Initialise la liste des rôles si elle est nulle
        if (utilisateurDto.getRoles() == null) {
            utilisateurDto.setRoles(new HashSet<>());
        }

        for (RolesDto role : utilisateurRoleDto.getRoles()) {
            // Ajout si non déjà présent
            if (!utilisateurDto.getRoles().contains(role)) {
                utilisateurDto.getRoles().add(role);
            }
        }
        utilisateurRepository.save(utilisateurMapper.toEntity(utilisateurDto));
        return "Rôles ajoutés à l'utilisateur.";
    }


    @Override
    public String deleteRolesUser(Long idUser, Long idRole) {
        if (idUser == null) {
            throw new EntityNotFoundException("Utilisateur introuvable", ErrorCodes.UTILISATEUR_NOT_FOUND);
        }
        if (idRole == null) {
            throw new EntityNotFoundException("Rôle introuvable", ErrorCodes.ROLE_NOT_FOUND);
        }

        UtilisateurDto optionalUser = utilisateurService.findById(idUser);

        Utilisateur utilisateur = utilisateurMapper.toEntity(optionalUser);


        Roles role = rolesRepository.findById(idRole)
                .orElseThrow(() -> new EntityNotFoundException("Rôle introuvable avec l'ID " + idRole, ErrorCodes.ROLE_NOT_FOUND));

        System.out.println(utilisateur.getRoles().size());
        if (utilisateur.getRoles().contains(role)) {
            utilisateur.getRoles().remove(role);
        }else {
            throw new InvalidOperationException("le role avec l'ID " + idRole + " n'est pas attribué à l'utilisteur " + utilisateur.getLogin());
        }
        utilisateurRepository.save(utilisateur);
        return "Rôle supprimé avec succès à l'utilisateur.";
    }

    @Override
    public UtilisateurRoleDto listRoleOfUsers(Long userId) {
        Utilisateur utilisateur = utilisateurRepository.findUtilisateurWithRoles(userId)
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur introuvable", ErrorCodes.UTILISATEUR_NOT_FOUND));

        List<Roles> roles = rolesRepository.findAllRolesOfUser(userId);

        UtilisateurRoleDto dto = new UtilisateurRoleDto();
        dto.setUtilisateurDto(utilisateurMapper.toDto(utilisateur));
        dto.setRoles(roles.stream()
                .map(rolesMapper::toDto)
                .collect(Collectors.toSet()));
        return dto;
    }
}


