package com.example.finalshop.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.bookshop.developia.entity.AuthorityEntity;
import com.bookshop.developia.entity.UserEntity;
import com.bookshop.developia.repository.AuthorityRepository;
import com.bookshop.developia.repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private AuthorityRepository authorityRepository; 

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
       
        UserEntity userEntity = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("İstifadəçi tapılmadı: " + username));

      
        List<GrantedAuthority> authorities = new ArrayList<>();

        List<AuthorityEntity> authorityEntities = authorityRepository.findAuthoritiesByUsername(username);

        for (AuthorityEntity auth : authorityEntities) {
            authorities.add(new SimpleGrantedAuthority(auth.getAuthority()));
        }

        return new User(
                userEntity.getUsername(),
                userEntity.getPassword(),
                userEntity.getEnabled(),  
                true, 
                true, 
                true, 
                authorities
        );
    }
}