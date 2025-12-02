package com.example.finalshop.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.example.finalshop.config.JwtTokenProvider;
import com.example.finalshop.dto.JwtResponse;
import com.example.finalshop.dto.LoginRequestDTO;
import com.example.finalshop.repository.AuthorityRepository;

@Service
public class AuthService{

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtTokenProvider tokenProvider;
	@Autowired
	private AuthorityRepository repository;

	public void addUserAuthorities(String username) {
		repository.addUserAuthorities(username);

	}
	

    public JwtResponse authenticateUser(LoginRequestDTO loginRequest) {

        Authentication authentication = authenticationManager.authenticate(
                (Authentication) new UsernamePasswordAuthenticationToken(
                        loginRequest.getUsername(),
                        loginRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwt = tokenProvider.generateToken(authentication);

        return new JwtResponse(jwt);
    }
}