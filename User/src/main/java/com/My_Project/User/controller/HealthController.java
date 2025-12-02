package com.My_Project.User.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/health-check")
public class HealthController {

    @GetMapping("hello")
    public String getHealth() {
        return "Health OK";
    }
}
