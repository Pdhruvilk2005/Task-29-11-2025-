package com.My_Project.User.service;

import com.My_Project.User.DTO.ResponseDTO;
import com.My_Project.User.model.User;
import com.My_Project.User.repo.UserRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {


    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserServiceImpl(UserRepo userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public ResponseEntity<ResponseDTO> checkUser(User user) {
        if (userRepo.findByUsername(user.getUsername()).isPresent()) {
            String encodedPassword = passwordEncoder.encode(user.getPassword());
            user.setPassword(encodedPassword);
            userRepo.save(user);
            return new ResponseEntity<>(new ResponseDTO(200, new Date(), "user register successfully", null), HttpStatus.ACCEPTED);
        } else {
            return new ResponseEntity<>(new ResponseDTO(406, new Date(), null, "user is not found"), HttpStatus.NOT_ACCEPTABLE);
        }
    }

    @Override
    public ResponseEntity<ResponseDTO> addUser(User user) {

        if (userRepo.findByUsername(user.getUsername()).isPresent()) {
            return new ResponseEntity<>(new ResponseDTO(406, new Date(), null, "user is already register"), HttpStatus.NOT_ACCEPTABLE);
        } else {
            String encodedPassword = passwordEncoder.encode(user.getPassword());
            user.setPassword(encodedPassword);
            userRepo.save(user);
            return new ResponseEntity<>(new ResponseDTO(202, new Date(), "user register successfully", null), HttpStatus.ACCEPTED);
        }
    }

    @Override
    public List<User> getAll() {
        return userRepo.findAll();
    }

    @Override
    public void UpdateUser(User user) {
        userRepo.save(user);
    }

    @Override
    public void deleteUser(int id) {
        userRepo.deleteById(id);
    }

    @Override
    public User getUser(int id) {
        return userRepo.findById(id).orElse(null);
    }
}
