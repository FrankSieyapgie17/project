package com.licence.project.service.auth;


import com.licence.project.Exception.EntityNotFoundException;
import com.licence.project.dto.UtilisateurDto;
import com.licence.project.mapper.UtilisateurMapper;
import com.licence.project.models.auth.ExtendedUser;
import com.licence.project.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CustumUserDetailService implements UserDetailsService {

    private final UtilisateurRepository utilisateurRepository;

    private final UtilisateurMapper utilisateurMapper;


    @Override
    public UserDetails loadUserByUsername(String login) throws UsernameNotFoundException {


        log.debug("loadUserByUsername {}", login);
        System.out.println("\n loadUserByUsername");
        UtilisateurDto utilisateur = utilisateurRepository.findByLogin(login).map(user-> {System.out.println();
        return utilisateurMapper.toDto(user);}).orElseThrow(()-> new EntityNotFoundException("Ce login n'existe pas dans notre système"));

        System.out.println(utilisateur.getRoles());
        List<SimpleGrantedAuthority> authorities = new ArrayList<>();
        utilisateur.getRoles().forEach(role -> authorities.add(new SimpleGrantedAuthority("ROLE_" +role.getLibelle())));
        return new ExtendedUser(utilisateur.getLogin(), utilisateur.getPassword(), authorities );
    }



    /*private org.springframework.security.core.userdetails.User createSpringSecurityUser(String login, UtilisateurDto userDto) {
        List<GrantedAuthority> authorities = userDto.getRoles().stream()
                .map(authority -> new SimpleGrantedAuthority(authority.getLibelle()))
                .collect(Collectors.toList());
        return new org.springframework.security.core.userdetails.User(userDto.getLogin(),
                userDto.getPassword(),
                authorities);
    }

     */
}






