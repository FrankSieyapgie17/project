package com.licence.project.controller;


import com.licence.project.Utils.JwtUtils;
import com.licence.project.Utils.ServiceUtils;
import com.licence.project.controller.Api.AuthenticationApi;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.dto.auth.AuthentificationRequest;
import com.licence.project.dto.auth.AuthentificationResponse;
import com.licence.project.mapper.UtilisateurMapper;
import com.licence.project.models.auth.ExtendedUser;
import com.licence.project.service.auth.CustumUserDetailService;
import com.licence.project.service.auth.LogoutService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()
@RequiredArgsConstructor
public class AuthenticationController implements AuthenticationApi {

    private final UtilisateurMapper utilisateurMapper;
    private AuthenticationManager authenticationManager;
    private CustumUserDetailService custumUserDetailService;
    private final JwtUtils jwtUtils;
    private final LogoutService logoutService;
    private final ServiceUtils serviceUtils;

    @Override
    public AuthentificationResponse authenticate(@RequestBody AuthentificationRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getLogin(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = custumUserDetailService.loadUserByUsername(request.getLogin());

        final String jwt = jwtUtils.generateToken((ExtendedUser) userDetails);

        return AuthentificationResponse.builder().token(jwt).build();
    }

    @Override
    public UtilisateurDto currentUser() {
        return utilisateurMapper.toDto(serviceUtils.currentUser());
    }

    @Override
    public void logout(HttpServletRequest request, HttpServletResponse response, Authentication authentication) {
        logoutService.logout(request, response, authentication);
    }

}
