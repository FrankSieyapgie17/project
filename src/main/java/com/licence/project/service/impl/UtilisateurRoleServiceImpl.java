package com.licence.project.service.impl;

import com.licence.project.dto.RolesDto;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.UtilisateurRoleDto;
import com.licence.project.mapper.UtilisateurMapper;
import com.licence.project.models.Utilisateur;
import com.licence.project.repository.UtilisateurRepository;
import com.licence.project.service.UtilisateurRoleService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;


@RequiredArgsConstructor
@Service
public class UtilisateurRoleServiceImpl implements UtilisateurRoleService {
    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;

    @Override
    public String addRolesUser(UtilisateurRoleDto utilisateurRoleDto) {
        // Vérifier si l'utilisateur existe
        Optional<Utilisateur> utilisateurOpt = utilisateurRepository.findByEmail(
                utilisateurRoleDto.getUtilisateurDto().getEmail());

        if (utilisateurOpt.isEmpty()) {
            return "Utilisateur non trouvé";
        }

        // Obtenir l'utilisateur et ses rôles actuels

        UtilisateurDto utilisateurDto = utilisateurMapper.toDto(utilisateurOpt.get());
        Set<RolesDto> actuelRole = utilisateurDto.getRoles();
        Set<RolesDto> neuRoles = utilisateurRoleDto.getRoles();

        if (neuRoles == null || neuRoles.isEmpty()) {
            return "Aucun rôle à ajouter";
        }

        // Initialiser les rôles si null
        if (actuelRole == null) {
            actuelRole = new HashSet<>();
        }

        // Créer un nouveau set pour éviter la modification concurrente
        Set<RolesDto> finalRole = new HashSet<>(actuelRole);

        // Ajouter les nouveaux rôles (sans doublons grâce au Set)
        finalRole.addAll(neuRoles);

        // Sauvegarder seulement si changement
        if (!finalRole.equals(actuelRole)) {
            utilisateurDto.setRoles(finalRole);
            utilisateurRepository.save(utilisateurMapper.toEntity(utilisateurDto));
            return "Rôles ajoutés avec succès à l'utilisateur ";
        }

        return "Aucun nouveau rôle à ajouter";
    }
}



/*  public String addRolesUser(UtilisateurRoleDto utilisateurRoleDto) {
       Optional<Utilisateur> opUtilisateur = utilisateurRepository.findByEmail(utilisateurRoleDto.getUtilisateurDto().getEmail());
       UtilisateurDto opUtilisateurDto = utilisateurMapper.toDto(opUtilisateur.get());
        if (utilisateurRoleDto.getRoles() != null) {
            for (RolesDto roles : utilisateurRoleDto.getRoles()) {
                if (opUtilisateurDto.getRoles() != null){
                    opUtilisateurDto.getRoles().add(roles);
                } else if (utilisateurRoleDto.getRoles() != null) {
                    if(utilisateurRoleDto.getRoles().contains(roles)){
                        opUtilisateurDto.getRoles().remove(roles);
                    }
                } else {
                    opUtilisateurDto.setRoles(utilisateurRoleDto.getRoles());
                }
            }
            utilisateurRepository.save(utilisateurMapper.toEntity(opUtilisateurDto));
        }
        return "Roles ajouter a l'utilisaeur";
    }
}

 */
