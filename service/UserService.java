package com.example.finalshop.service;

import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.finalshop.dto.RegisterRequestDTO;
import com.example.finalshop.dto.UserDetailsResponseDTO;
import com.example.finalshop.entity.UserEntity;
import com.example.finalshop.exception.CustomException;
import com.example.finalshop.exception.Messages;
import com.example.finalshop.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class UserService {
    @Autowired
    private UserRepository userRepo;
    @Autowired
    private ModelMapper mapper;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public void checkEmailExists(String email) {
        if (((Optional<UserEntity>) userRepo.findByEmail(email)).isPresent()) {
            throw new CustomException(Messages.EMAIL_EXISTS);
        } 
    }
    public void checkUsernameExists(String username) {
        if (userRepo.findByUsername(username).isPresent()) {
            throw new CustomException(Messages.USER_EXISTS);
        }
    }
    public void register(RegisterRequestDTO req) {
        checkEmailExists(req.getEmail());
        checkUsernameExists(req.getUsername());
        UserEntity en = mapper.map(req, UserEntity.class);
        String encodedPassword = passwordEncoder.encode(en.getPassword());
        en.setPassword(encodedPassword);
        en.setEnabled(true);
        userRepo.save(en);
    }
    public UserEntity findByUsername(String username) {
        return userRepo.findByUsername(username)
                .orElseThrow(() -> new CustomException(Messages.USER_NOT_FOUND));
    }
    public UserDetailsResponseDTO getUserDetails(String username) {
        UserEntity user = findByUsername(username);
        return mapper.map(user, UserDetailsResponseDTO.class);
    }
}