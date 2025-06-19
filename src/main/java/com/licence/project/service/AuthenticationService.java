package com.licence.project.service;

import com.licence.project.dto.auth.AuthentificationRequest;
import com.licence.project.dto.auth.AuthentificationResponse;

public interface AuthenticationService {

    AuthentificationResponse authenticationByLoginAndPassword(AuthentificationRequest authentificationRequest);
}
