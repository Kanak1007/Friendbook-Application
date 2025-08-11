package com.Friendbook.in.Friendbook.controller;

import com.Friendbook.in.Friendbook.dto.UserLoginReq;
import com.Friendbook.in.Friendbook.dto.UserRegisterReq;
import com.Friendbook.in.Friendbook.dto.UserResponseDto;
import com.Friendbook.in.Friendbook.service.Specificservice.Userservice;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/user")
public class Usercontroller {



    private final Userservice userservice;




    @PostMapping("/register")
    public ResponseEntity<UserResponseDto> register(@Valid @RequestBody UserRegisterReq request) {
        return new ResponseEntity<>(userservice.saveuser(request), HttpStatus.OK);
    }


    @PostMapping("/login")
    public ResponseEntity<Boolean> loginUser(@Valid @RequestBody UserLoginReq request) {
        boolean isAuthenticated = userservice.loginUser(request);
        return new ResponseEntity<>(isAuthenticated, HttpStatus.OK);
    }



}








