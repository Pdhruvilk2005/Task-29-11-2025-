package com.My_Project.User.jwtConfig;

import com.My_Project.User.DTO.ResponseDTO;
import com.My_Project.User.model.User;
import com.My_Project.User.repo.UserRepo;
import lombok.Data;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Date;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtUtil jwtUtil;
    private final UserRepo userRepository;

    public AuthController(AuthenticationManager authManager, JwtUtil jwtUtil, UserRepo userRepository) {
        this.authManager = authManager;
        this.jwtUtil = jwtUtil;
        this.userRepository = userRepository;
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseDTO> login(@RequestBody LoginRequest request) {
        Authentication auth = authManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        User user = userRepository.findByUsername(request.getUsername()).get();

        return new ResponseEntity<>(new ResponseDTO(200, new Date(), jwtUtil.generateToken(user.getUsername(), user.getRole()), null), HttpStatus.OK);
    }

    @Data
    static class LoginRequest {
        private String username;
        private String password;
    }
}

