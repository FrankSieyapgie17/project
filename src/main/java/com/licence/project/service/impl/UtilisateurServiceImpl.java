package com.licence.project.service.impl;

import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.Exception.ErrorCodes;
import com.licence.project.Exception.InvalidEntity;
import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.Utils.ServiceUtils;
import com.licence.project.configuration.ApplicationProperties;
import com.licence.project.dto.*;
import com.licence.project.mapper.RolesMapper;
import com.licence.project.mapper.UtilisateurMapper;
import com.licence.project.models.Log;
import com.licence.project.models.Utilisateur;
import com.licence.project.repository.LogRepository;
import com.licence.project.repository.UtilisateurRepository;
import com.licence.project.service.LogService;
import com.licence.project.service.UtilisateurService;
import com.licence.project.validator.UtilisateurValidator;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.licence.project.Utils.MethodeUtils.getPrefixDocumentByDate;

@Service
@RequiredArgsConstructor
@Slf4j
public class UtilisateurServiceImpl implements UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;
    private final UtilisateurMapper utilisateurMapper;
    private final UtilisateurValidator utilisateurValidator;
    private final RolesMapper rolesMapper;
    private final PasswordEncoder passwordEncoder;
    private final ServiceUtils serviceUtils;
    private final LogService logService;
    private final ApplicationProperties applicationProperties;
    private final LogRepository logRepository;

    @Override
    public List<UtilisateurDto> utilisateurList() {
        return utilisateurRepository.findAll()
                .stream().map(utilisateurMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public UtilisateurDto findById(Long id) {
        if (id == null) {
            log.error("Utilisateur introuvable");
            return null;
        }
        return utilisateurRepository.findById(id).
                map(utilisateurMapper::toDto)
                .orElseThrow(() ->
                new EntityNotFoundException("L'utilisateur dont l'ID est " + id + "est introuvable", ErrorCodes.UTILISATEUR_NOT_FOUND));
    }

    @Override
    public String update(UtilisateurDto utilisateurDto) {
        UtilisateurDto oldUtilisateurDto = findById(utilisateurDto.getId());
        updateUser(oldUtilisateurDto);

        return "Mise à jour effectuée avec succès";
    }

    private void updateUser(UtilisateurDto dto) {
        if (dto == null || dto.getId() == null) {
            throw new InvalidOperationException("Le DTO ou l'ID ne peut pas être null");
        }
        addImage(dto);
        Utilisateur user = utilisateurRepository.findById(dto.getId())
                .orElseThrow(() -> new EntityNotFoundException("Utilisateur non trouvé", ErrorCodes.UTILISATEUR_NOT_FOUND));


        user.setEmail(dto.getEmail());
        user.setTel(dto.getTel());
        user.setNom(dto.getNom());
        user.setLogin(dto.getLogin());

        utilisateurRepository.save(user);
    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            log.error("Utilisateur introuvable");
            return;
        }
        utilisateurRepository.deleteById(id);
    }

    @Override
    public UtilisateurDto creer(UtilisateurDto utilisateurDto) {
        List<String> errors = UtilisateurValidator.validation(utilisateurDto);
        if (!errors.isEmpty()) {
            log.error("Informations de l'utilisateur invalid {}", utilisateurDto);
            throw new InvalidEntity("L'utiisateur n'est pas valide", ErrorCodes.INVALID_UTILISATEUR, errors);
        }

        if (userAlreadyExist(utilisateurDto.getEmail())) {
            throw new InvalidEntity("Cet email exite déjà dans la BD", ErrorCodes.UTILISATEUR_ALREADY_EXITS, errors);
        }
        utilisateurDto.setPassword(passwordEncoder.encode(utilisateurDto.getPassword()));
        addImage(utilisateurDto);
        Log loggeur =  logService.logAction("Ajout d'un utilisateur","create","table utilisateur", utilisateurMapper.toDto(serviceUtils.currentUser()));
        logRepository.save(loggeur);
        return utilisateurMapper.toDto(utilisateurRepository.save(utilisateurMapper.toEntity(utilisateurDto)));
    }


    private boolean userAlreadyExist(String email) {
        Optional<Utilisateur> utilisateur = utilisateurRepository.findByEmail(email);
        return utilisateur.isPresent();
    }

    @Override
    public UtilisateurDto findByNom(String name) {
        if (!StringUtils.hasLength(name)) {
            log.error("Utilisateur introuvable");
            return null;
        }
        Optional<Utilisateur> opUtilisateur = utilisateurRepository.findByNom(name);
        UtilisateurDto opUtilisateurDto = utilisateurMapper.toDto(opUtilisateur.get());
        return Optional.of(opUtilisateurDto).orElseThrow(() ->
                new EntityNotFoundException("L'utilisateur dont le nom est " + name + " est introuvable", ErrorCodes.UTILISATEUR_NOT_FOUND));
    }

    @Override
    public UtilisateurDto findByEmail(String email) {

        if (!StringUtils.hasLength(email)) {
            log.error("Utilisateur introuvable!");
            return null;
        }
        return utilisateurRepository.findByEmail(email).map(utilisateurMapper::toDto).orElseThrow(
                () -> new EntityNotFoundException("L'utilisateur dont l'eamil est" + email + " est introuvable", ErrorCodes.UTILISATEUR_NOT_FOUND)
        );
    }

    @Override
    public UtilisateurDto findByLogin(String login) {
        if (!StringUtils.hasLength(login)) {
            log.error("Utilisateur introuvable!");
            throw new  EntityNotFoundException("utilisateur introuvble", ErrorCodes.UTILISATEUR_NOT_FOUND);
        }

        System.out.println("findByLogin   " + utilisateurRepository.findByLogin(login).toString());
        return utilisateurRepository.findByLogin(login).map(utilisateurMapper::toDto).orElseThrow(
                () -> new EntityNotFoundException("L'utilisateur dont le login est" + login + " est introuvable dans notre système", ErrorCodes.UTILISATEUR_NOT_FOUND)
        );
    }

    @Override
    public String resetPassword(String login) {
        if(!StringUtils.hasLength(login)) {
            throw new InvalidOperationException("Impossible de réinitialiser le mot de passe sans founir un login valide");
        }
        UtilisateurDto dto = findByLogin(login);
        dto.setPassword(passwordEncoder.encode(dto.getPassword()));
        utilisateurRepository.save(utilisateurMapper.toEntity(dto));
        return "Votre mot de passe a été réinitialisé avec succès";
    }

    private void validateEntityChangePassword(ChandePasswordDto change) {
        UtilisateurDto userDto = utilisateurMapper.toDto(serviceUtils.currentUser());
        if (!passwordEncoder.matches(change.getOldPassword(), userDto.getPassword())) {
            throw new InvalidOperationException("Impossible de modifier le mot de passe car votre ancien mot de passe n'est pas correct");
        }
    }


    public String changePassword(ChandePasswordDto bean) {
        List<String> errors = utilisateurValidator.changePasswordValidator(bean);
        if (!errors.isEmpty()) {
            log.error("ChandePasswordDto invalide, {}", bean);
            throw new InvalidEntity("Les éléments pour le changement du mot de passe ne sont pas valides", ErrorCodes.UTILISATEUR_CHANGE_PASSWORD_NOT_VALID ,errors);
        }
        validateEntityChangePassword(bean);
        UtilisateurDto userDto = findByEmail(bean.getEmail());
        userDto.setPassword(passwordEncoder.encode(bean.getMotDePasse()));
        utilisateurMapper.toDto(utilisateurRepository.save(utilisateurMapper.toEntity(userDto)));
        return "Votre mot de passe a été changé avec succès";
    }

    @Override
    public UtilisateurDto getCurrentUser() {
        return utilisateurMapper.toDto(serviceUtils.currentUser());
    }

    public void addImage( UtilisateurDto utilisateurDto) {
        String prefixe = getPrefixDocumentByDate();
        String fileStore = applicationProperties.getUpload().getResourcesServerStore() + prefixe + "_" + utilisateurDto.getExtension();
        String fileUrl = applicationProperties.getUpload().getResourcesServerStoreUrl() + prefixe + "_" + utilisateurDto.getExtension();
        if (utilisateurDto.getByteImage()!= null) {
            try (FileOutputStream fileOutputStream = new FileOutputStream(fileStore)) {

                // a ce niveau on  reconstruire l'image puis on enregistre

                fileOutputStream.write(utilisateurDto.getByteImage());
                utilisateurDto.setImage(fileUrl);

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }



}
