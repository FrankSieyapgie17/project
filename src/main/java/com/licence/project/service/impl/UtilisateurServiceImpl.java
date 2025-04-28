package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.dto.RolesDto;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.UtilisateurRoleDto;
import com.licence.project.mapper.RolesMapper;
import com.licence.project.mapper.UtilisateurMapper;
import com.licence.project.models.Utilisateur;
import com.licence.project.repository.UtilisateurRepository;
import com.licence.project.service.UtilisateurService;
import com.licence.project.validator.UtilisateurValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Slf4j
@Service
public class UtilisateurServiceImpl implements UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;
    private final UtilisateurValidator utilisateurValidator;
    private final RolesMapper rolesMapper;

    @Override
    public List<UtilisateurDto> utilisateurList() {
        return this.utilisateurRepository.findAll()
                .stream().map(this.utilisateurMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public UtilisateurDto findById(Long id) {
        if (id == null) {
            log.error("Utilisateur introuvable");
            return null;
        }
        Optional<Utilisateur> opUtilisateur = this.utilisateurRepository.findById(id);
        UtilisateurDto opUtilisateurDto = this.utilisateurMapper.toDto((opUtilisateur.get()));
        return Optional.of(opUtilisateurDto).orElseThrow(() ->
                new EntityNotFoundException("L'utilisateur dont l'ID est " + id + "est introuvable", ErrorCodes.UTILISATEUR_NOT_FOUND));
    }

    @Override
    public String update(UtilisateurDto utilisateurDto) {
      if(utilisateurDto.getId() != null){
        utilisateurMapper.toDto(this.utilisateurRepository.save(this.utilisateurMapper.toEntity(utilisateurDto)));
        }
      return "Mise à jour effectuée avec succès";
    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            log.error("Utilisateur introuvable");
            return;
        }
        this.utilisateurRepository.deleteById(id);
    }

    @Override
    public UtilisateurDto creer(UtilisateurDto utilisateurDto) {

        List<String> errors = this.utilisateurValidator.validation(utilisateurDto);
        if (!errors.isEmpty()) {
            log.error("Informations de l'utilisateur invalid {}", utilisateurDto);
            throw new InvalidEntity("L'utiisateur n'est pas valide", ErrorCodes.INVALID_UTILISATEUR, errors);
        }
        return this.utilisateurMapper.toDto(this.utilisateurRepository.save(this.utilisateurMapper.toEntity(utilisateurDto)));
    }

    @Override
    public UtilisateurDto findByNom(String name) {
        if (!StringUtils.hasLength(name)) {
            log.error("Utilisateur introuvable");
            return null;
        }
        Optional<Utilisateur> opUtilisateur = this.utilisateurRepository.findByNom(name);
        UtilisateurDto opUtilisateurDto = this.utilisateurMapper.toDto(opUtilisateur.get());
        return Optional.of(opUtilisateurDto).orElseThrow(() ->
                new EntityNotFoundException("L'utilisateur dont le nom est " + name + " est introuvable", ErrorCodes.UTILISATEUR_NOT_FOUND));
    }

    @Override
    public UtilisateurDto findByEmail(String email) {
        if (!StringUtils.hasLength(email)) {
            log.error("Utilisateur introuvable!");
            return null;
        }
        Optional<Utilisateur> utilisateur = this.utilisateurRepository.findByEmail(email);
        UtilisateurDto utilisateurDto = this.utilisateurMapper.toDto(utilisateur.get());
        return Optional.of(utilisateurDto).orElseThrow(() -> new EntityNotFoundException("L'utilisateur dont l'eamil est" + email + " est introuvable", ErrorCodes.UTILISATEUR_NOT_FOUND));
    }

}
