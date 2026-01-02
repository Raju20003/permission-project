package com.permission.example.service.Impl;

import com.permission.example.dto.Role.RoleDTO;
import com.permission.example.dto.Response.DataResponse;
import com.permission.example.dto.Response.ListResponse;
import com.permission.example.dto.Response.MessageResponse;

public interface RoleService {
    MessageResponse addRole(RoleDTO roleDTO);
    DataResponse getByRoleId(Integer roleId);
    MessageResponse addRoleWithPermission(RoleDTO roleDTO);
    ListResponse getAllRole();
    ListResponse getPermissionByRoleId(Integer roleId);
    MessageResponse update(RoleDTO roleDTO);
    MessageResponse softDelete(Integer roleId);
    ListResponse deleted();
    MessageResponse restore(Integer roleId);
}
