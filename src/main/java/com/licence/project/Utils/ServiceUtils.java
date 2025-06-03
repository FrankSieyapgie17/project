package com.licence.project.Utils;

import com.licence.project.models.Utilisateur;
import com.licence.project.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ServiceUtils {

    private final UtilisateurRepository utilisateurRepository;

    public Utilisateur currentUser() {
        final String email = SecurityUtils.getCurrentUserLogin();
        Optional<Utilisateur> currentUser = utilisateurRepository.findByEmail(email);
        return currentUser.orElse(null);
    }
}
