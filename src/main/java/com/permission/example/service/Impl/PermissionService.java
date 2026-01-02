package com.permission.example.service.Impl;

import com.permission.example.dto.Permission.PermissionDTO;
import com.permission.example.dto.Response.DataResponse;
import com.permission.example.dto.Response.ListResponse;
import com.permission.example.dto.Response.MessageResponse;

public interface PermissionService {

    MessageResponse addPermission(PermissionDTO permissionDTO);
    MessageResponse updatePermission(PermissionDTO permissionDTO);
    DataResponse getPermissionById(Integer permissionId);
    ListResponse getAllPermission();
    MessageResponse restore(Integer permissionId);
    MessageResponse softDelete(Integer permissionId);
    ListResponse deleted();
}
