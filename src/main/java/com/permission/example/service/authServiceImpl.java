package com.permission.example.service;

import com.permission.example.config.jwt.JwtService;
import com.permission.example.dto.Insert.LoginDTO;
import com.permission.example.dto.Response.DataResponse;
import com.permission.example.dto.Response.MessageResponse;
import com.permission.example.entity.User;
import com.permission.example.exception.ResourceNotFoundException;
import com.permission.example.repository.UserRepository;
import com.permission.example.service.Impl.AuthService;
import com.permission.example.util.AppUtil;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class authServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthenticationManager manager;
    private final AppUtil appUtil;

    public authServiceImpl(UserRepository userRepository, JwtService jwtService, AppUtil appUtil, AuthenticationManager manager) {
        this.userRepository = userRepository;
        this.jwtService = jwtService;
        this.appUtil = appUtil;
        this.manager = manager;
    }

    @Override
    public DataResponse login(LoginDTO loginDTO) { // Authenticate user by email
        doAuthenticate(loginDTO.getEmail(),loginDTO.getPassword());
        User user = userRepository.findByEmail(loginDTO.getEmail());
        if(user == null){
            throw new ResourceNotFoundException("User not found!");
        }
        String token = jwtService.generateToken(user.getUsername());
        user.setAuthToken(token);
        userRepository.save(user);
        return new DataResponse( true, HttpStatus.OK, appUtil.EntityToLoginResponseDTO(user,token));
    }

    @Override
    public MessageResponse logout(String authHeader){
        String token = authHeader.substring(7); // remove "Bearer "
        User user = userRepository.findByAuthToken(token);
        if(user == null){
            throw new ResourceNotFoundException("User not found!");
        }
        // Invalidate the token
        user.setAuthToken(null);
        userRepository.save(user);
        return new MessageResponse(true, HttpStatus.OK,"Logout successfully");
    }


    private void doAuthenticate(String username, String password) {
        UsernamePasswordAuthenticationToken authInputToken = new UsernamePasswordAuthenticationToken(username, password);
        try {
            manager.authenticate(authInputToken);
        } catch (Exception ex) {
            throw new BadCredentialsException("Invalid username or password");
        }
    }

}
