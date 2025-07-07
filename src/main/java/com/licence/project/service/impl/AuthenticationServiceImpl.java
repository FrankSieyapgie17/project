package com.licence.project.service.impl;


import com.licence.project.Exception.InvalidOperationException;
import com.licence.project.Utils.JwtUtils;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.auth.AuthentificationRequest;
import com.licence.project.dto.auth.AuthentificationResponse;
import com.licence.project.dto.auth.TokenDto;
import com.licence.project.mapper.UtilisateurMapper;
import com.licence.project.models.Utilisateur;
import com.licence.project.models.auth.Token;
import com.licence.project.models.enumeration.TokenType;
import com.licence.project.repository.TokenRepository;
import com.licence.project.service.AuthenticationService;
import com.licence.project.service.UtilisateurService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class AuthenticationServiceImpl implements AuthenticationService {
    private final UtilisateurService utilisateurService;
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder;
    private final UtilisateurMapper utilisateurMapper;
    private final TokenRepository tokenRepository;

    @Override
    public AuthentificationResponse authenticationByLoginAndPassword(AuthentificationRequest authentificationRequest) {
        System.out.println(authentificationRequest.getLogin());

        System.out.println("Le login est :==" + authentificationRequest.getLogin());
        UtilisateurDto userDto = utilisateurService.findByLogin(authentificationRequest.getLogin());


        boolean response = comparePasswordForAuthenticate(authentificationRequest.getPassword(), userDto.getPassword());

        validFieldAuthenticate(response, userDto);

        String jwtToken = jwtUtils.generateToken(userDto);
        revokeAllUserToken(userDto);
        saveUserToken(utilisateurMapper.toEntity(userDto), jwtToken);
        return AuthentificationResponse.builder()
                .token(jwtToken)
                .message("Vous êtes maintenant connecté à la plateforme")
                .build();
    }

    public boolean comparePasswordForAuthenticate(String password, String EcryptPassword) {
        return passwordEncoder.matches(password, EcryptPassword);
    }

    private void validFieldAuthenticate(boolean response, UtilisateurDto  userDto) {
        if(!response) {
            throw new InvalidOperationException("Nom d'utilisateur ou mot de passe incorrect");
        }
    }

    private void saveUserToken(Utilisateur user, String jwtToken) {
        Token token = Token.builder()
                .user(user)
                .expired(false)
                .revoked(false)
                .value(jwtToken)
                .tokenType(TokenType.BEARER)
                .build();
        tokenRepository.save(token);
    }

    private void revokeAllUserToken(UtilisateurDto user) {
        var validUserToken = tokenRepository.findAllValidTokenByUser(user.getId());
        if(validUserToken.isEmpty())
            return;
        validUserToken.forEach(token -> {
            token.setExpired(true);
            token.setRevoked(true);
        });
        tokenRepository.saveAll(validUserToken);

    }
}
