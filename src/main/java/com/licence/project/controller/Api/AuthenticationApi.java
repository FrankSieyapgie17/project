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
import org.springframework.web.bind.annotation.RequestMapping;

import static com.licence.project.Utils.Constance.APP_ROOT;

@Api(APP_ROOT + "/auth")
public interface AuthenticationApi {

    @PostMapping(path = APP_ROOT + "/auth/loginEtpassword", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    AuthentificationResponse authenticationByLoginAndPassword(@RequestBody AuthentificationRequest request);


    @GetMapping(path =APP_ROOT + "/auth/user/getCurrentUserAuth", produces = MediaType.APPLICATION_JSON_VALUE)
    UtilisateurDto getCurrentUserAuth();

    @GetMapping(path = APP_ROOT + "/auth/logout")
    void logout(HttpServletRequest request, HttpServletResponse response, Authentication authentication);

}
