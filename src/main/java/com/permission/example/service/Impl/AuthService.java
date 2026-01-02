package com.permission.example.service.Impl;

import com.permission.example.dto.Insert.LoginDTO;
import com.permission.example.dto.Response.DataResponse;
import com.permission.example.dto.Response.MessageResponse;

public interface AuthService {
    DataResponse login(LoginDTO loginDTO);
    MessageResponse logout(String authHeader);
}
