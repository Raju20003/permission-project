package com.permission.example.dto.Role;

import com.permission.example.dto.Permission.PermissionDTO;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class RoleDTO {

    private Integer roleId;

    private String roleName;

    private List<PermissionDTO> permissions;
}