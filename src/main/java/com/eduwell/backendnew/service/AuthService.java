package com.eduwell.backendnew.service;

import com.eduwell.backendnew.dto.LoginRequest;
import com.eduwell.backendnew.dto.LoginResponseData;
import com.eduwell.backendnew.dto.RegisterRequest;
import com.eduwell.backendnew.entity.User;
import com.eduwell.backendnew.exception.DuplicateEmailException;
import com.eduwell.backendnew.exception.InvalidCredentialsException;
import com.eduwell.backendnew.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(RegisterRequest request) {
        String email = request.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmail(email)) {
            throw new DuplicateEmailException("Email is already registered");
        }

        User user = new User(null, request.getName().trim(), email, passwordEncoder.encode(request.getPassword()), "student");

        userRepository.save(user);
    }

    public LoginResponseData login(LoginRequest request) {
        User user = userRepository.findByEmail(request.getEmail().trim().toLowerCase())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new InvalidCredentialsException("Invalid email or password");
        }

        return new LoginResponseData(user.getId(), user.getName(), user.getEmail(), null);
    }
}
