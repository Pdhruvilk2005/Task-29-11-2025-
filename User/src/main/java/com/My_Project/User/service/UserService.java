package com.My_Project.User.service;

import com.My_Project.User.DTO.ResponseDTO;
import com.My_Project.User.model.User;
import org.springframework.http.ResponseEntity;

import java.util.List;

public interface UserService {
    public ResponseEntity<ResponseDTO> checkUser(User user);

    ResponseEntity<ResponseDTO> addUser(User user);

    List<User> getAll();

    void UpdateUser(User user);

    void deleteUser(int id);

    User getUser(int id);
}