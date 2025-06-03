package com.licence.project.service.auth;


import com.licence.project.dto.UtilisateurDto;
import com.licence.project.models.auth.ExtendedUser;
import com.licence.project.service.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CustumUserDetailService implements UserDetailsService {
    private UtilisateurService utilisateurService;


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        UtilisateurDto utilisateur = utilisateurService.findByEmail(email);

        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        utilisateur.getRoles().forEach(role -> authorities.add(new SimpleGrantedAuthority(role.getLibelle())));
        return new ExtendedUser(utilisateur.getEmail(), utilisateur.getPassword(), authorities );
    }
}






