package com.My_Project.User.controller;

import com.My_Project.User.DTO.ResponseDTO;
import com.My_Project.User.model.User;
import com.My_Project.User.service.UserServiceImpl;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Date;


@Slf4j
@RestController
@RequestMapping("/user")
@Tag(name = "hello swagger", description = "yes it is working properly")
public class UserController {


    private final UserServiceImpl userService;
    private final PasswordEncoder passwordEncoder;

    @Autowired
    public UserController(UserServiceImpl userService) {
        this.userService = userService;
        this.passwordEncoder = new BCryptPasswordEncoder();
    }


    @GetMapping("/hello")
    public String hello() {
        return "hello java";
    }

    @PostMapping("/add")
    public ResponseEntity<ResponseDTO> addUser(@RequestBody User user) {
        return userService.addUser(user);
    }

    @PostMapping("/login")
    public ResponseEntity<ResponseDTO> login(@RequestBody User user) {
        return userService.checkUser(user);
    }

    @GetMapping("/all")
    public ResponseEntity<ResponseDTO> getAllUsers() {
        return new ResponseEntity<>(new ResponseDTO(200, new Date(), userService.getAll(), null), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ResponseDTO> getUser(@PathVariable Integer id) {
        if (userService.getUser(id) == null) {

            ResponseDTO errorDTO = new ResponseDTO(400, new Date(), null, "User not found");
            return new ResponseEntity<>(errorDTO, HttpStatus.BAD_REQUEST);
        } else {
            ResponseDTO dataDTO = new ResponseDTO(200, new Date(), userService.getUser(id), null);
            return new ResponseEntity<>(dataDTO, HttpStatus.OK);
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResponseDTO> updateUser(@PathVariable int id, @RequestBody User user) {
        if (userService.getUser(id) == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        } else {
            userService.UpdateUser(user);
            return new ResponseEntity<>(HttpStatus.ACCEPTED);
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ResponseDTO> deleteUser(@PathVariable int id) {
        if (userService.getUser(id) == null) {
            return new ResponseEntity<>(new ResponseDTO(400, new Date(), null, "User Not Found"), HttpStatus.NOT_FOUND);
        } else {
            userService.deleteUser(id);
            return new ResponseEntity<>(new ResponseDTO(200, new Date(), "user deleted successfully", null), HttpStatus.OK);
        }
    }
}
