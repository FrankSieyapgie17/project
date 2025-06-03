package com.licence.project.controller.Api;


import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.auth.AuthentificationRequest;
import com.licence.project.dto.auth.AuthentificationResponse;
import io.swagger.annotations.Api;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Api("authentification")
public interface AuthenticationApi {

    @PostMapping(path = "/authenticate/loginetpassword", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    AuthentificationResponse authenticate(@RequestBody AuthentificationRequest request);


    @GetMapping(path ="/auth/currentUser", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto currentUser();

    @GetMapping(path = "/logout")
    void logout(HttpServletRequest request, HttpServletResponse response, Authentication authentication);
}
