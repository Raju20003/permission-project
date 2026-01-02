package com.permission.example.service.Impl;

import com.permission.example.dto.Response.HttpResponse;
import com.permission.example.dto.User.UserDTO;
import com.permission.example.dto.Response.DataResponse;
import com.permission.example.dto.Response.ListResponse;
import com.permission.example.dto.Response.MessageResponse;

public interface UserService {
    MessageResponse addUser(UserDTO userDTO);
    DataResponse getByUserId(Integer userId);
    ListResponse getAllUser();
    MessageResponse update(UserDTO userDTO);
    MessageResponse softDelete(Integer userId);
    ListResponse deleted();
    MessageResponse restore(Integer userId);
    HttpResponse getAllUsersResponse(int page, int size, String sortBy, String sortDir, String search, boolean isDeleted, boolean isActive);
}
