package com.ntech.controller;

import java.util.List;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ntech.dto.req.UserRequestDto;
import com.ntech.dto.res.UserResponseDto;
import com.ntech.service.UserService;

@RestController
@RequestMapping("/api")
public class UserController {
    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/userSort")
    public List<UserResponseDto> authenticate(@RequestBody UserRequestDto request) {
        return service.authenticate(request);
    }
}
