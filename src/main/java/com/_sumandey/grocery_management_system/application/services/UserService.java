package com._sumandey.grocery_management_system.application.services;

import com._sumandey.grocery_management_system.application.signup.SignupRequest;
import com._sumandey.grocery_management_system.application.signup.SignupResponse;
import com._sumandey.grocery_management_system.domain.model.User;
import com._sumandey.grocery_management_system.domain.repository.RedisRepository;
import com._sumandey.grocery_management_system.domain.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final RedisRepository redisRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, RedisRepository redisRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.redisRepository = redisRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public SignupResponse signup(SignupRequest signupRequest) {
        String reservedUsername = redisRepository.getReservedUsername(signupRequest.getReservationId());
        if (reservedUsername == null || !reservedUsername.equals(signupRequest.getUsername())) {
            throw new RuntimeException("Invalid or expired reservation.");
        }

        if (userRepository.findByUsername(signupRequest.getUsername()).isPresent()) {
            throw new RuntimeException("Username already taken.");
        }

        User user = User.builder()
                .username(signupRequest.getUsername())
                .password(passwordEncoder.encode(signupRequest.getPassword()))
                .email(signupRequest.getEmail())
                .firstName(signupRequest.getFirstName())
                .lastName(signupRequest.getLastName())
                .build();

        user = userRepository.save(user);
        redisRepository.deleteReservedUsername(signupRequest.getReservationId());

        return new SignupResponse(user.getId(), user.getUsername());
    }
}
