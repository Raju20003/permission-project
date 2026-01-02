package com.permission.example.util;

import com.permission.example.dto.Role.RoleDTO;
import com.permission.example.dto.User.UserDTO;
import com.permission.example.dto.Permission.PermissionDTO;
import com.permission.example.dto.Response.LoginResponseDTO;
import com.permission.example.entity.Permission;
import com.permission.example.entity.Role;
import com.permission.example.entity.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class AppUtil {

    public LoginResponseDTO EntityToLoginResponseDTO(User user, String token) {
        LoginResponseDTO dto = new LoginResponseDTO();
        dto.setUserId(user.getUserId() != null ? user.getUserId() : null);
        dto.setEmail(user.getEmail() != null ? user.getEmail() : null);
        dto.setFullName(user.getFullName() != null ? user.getFullName() : null);
        dto.setRole(user.getRole() != null ? user.getRole().getRoleName() : null);
        dto.setPhoneNumber(user.getMobileNo() != null ? user.getMobileNo() : null);
        dto.setAuthToken(token != null ? "Bearer "+token : null);
        return dto;
    }

    public UserDTO EntityToUserDTO(User user){
        UserDTO userDTO = new UserDTO();
        userDTO.setUserId(user.getUserId() != null ? user.getUserId() : null);
        userDTO.setEmail(user.getEmail() != null ? user.getEmail() : null);
        userDTO.setFullName(user.getFullName() != null ? user.getFullName() :  null);
        userDTO.setPhoneNumber(user.getMobileNo() != null ? user.getMobileNo() : null);
        return userDTO;
    }

    public PermissionDTO EntityToPermissionDTO(Permission permission){
        PermissionDTO permissionDTO = new PermissionDTO();
        permissionDTO.setPermissionId(permission.getPermissionId() != null ? permission.getPermissionId() : null);
        permissionDTO.setPermissionName(permission.getPermissionName() != null ? permission.getPermissionName() : null);
        return permissionDTO;
    }

    public RoleDTO EntityToRoleDTO(Role role){
        RoleDTO roleDTO = new RoleDTO();
        roleDTO.setRoleId(role.getRoleId() != null ? role.getRoleId() : null);
        roleDTO.setRoleName(role.getRoleName() != null ? role.getRoleName() : null);
        return roleDTO;
    }

    public List<PermissionDTO> EntityToListPermissionDTO(List<Permission> permissions){
        List<PermissionDTO> permissionDTOs = new ArrayList<>();

        for(Permission permission : permissions){
            permissionDTOs.add(EntityToPermissionDTO(permission));
        }
        return permissionDTOs;
    }

    public List<RoleDTO> EntityToListRoleDTO(List<Role> roles){
        List<RoleDTO> roleDTOs = new ArrayList<>();

        for(Role role : roles){
            roleDTOs.add(EntityToRoleDTO(role));
        }
        return roleDTOs;
    }

    public List<UserDTO> EntityToListListUserDTO(List<User> users){
        List<UserDTO> userDTOs = new ArrayList<>();

        for(User user : users){
            userDTOs.add(EntityToUserDTO(user));
        }
        return userDTOs;
    }
}
