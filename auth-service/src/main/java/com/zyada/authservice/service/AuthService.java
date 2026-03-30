package com.zyada.authservice.service;

import com.zyada.authservice.dto.LoginRequestDto;
import com.zyada.authservice.repository.UserRepository;
import com.zyada.authservice.util.JwtUtil;
import io.jsonwebtoken.JwtException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public Optional<String> login(@Valid LoginRequestDto request) {

        return userRepository.findByEmail(request.getEmail())
                .filter(userEntity -> passwordEncoder.matches(request.getPassword(), userEntity.getPassword()))
                .map(u -> jwtUtil.generateToken(u.getEmail(),u.getRole()));
    }

    public boolean validateToken(String token) {
        try {
            jwtUtil.validateToken(token);
            return true;
        } catch (JwtException e){
            return false;
        }
    }

}
