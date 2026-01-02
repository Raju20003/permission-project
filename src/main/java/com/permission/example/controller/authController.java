package com.permission.example.controller;

import com.permission.example.dto.Insert.LoginDTO;
import com.permission.example.dto.Response.DataResponse;
import com.permission.example.dto.Response.MessageResponse;
import com.permission.example.service.Impl.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class authController {

    private final AuthService authService;

    public authController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<DataResponse> login(@Valid @RequestBody LoginDTO loginDTO) {
        return new ResponseEntity(authService.login(loginDTO), HttpStatus.OK);
    }

    @PutMapping("/logout")
    public ResponseEntity<MessageResponse> logout(@RequestHeader("Authorization") String authHeader) {
        return new ResponseEntity(authService.logout(authHeader),HttpStatus.OK);
    }
}
