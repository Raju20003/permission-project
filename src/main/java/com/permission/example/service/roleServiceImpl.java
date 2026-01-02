package com.permission.example.service;

import com.permission.example.dto.Role.RoleDTO;
import com.permission.example.dto.Permission.PermissionDTO;
import com.permission.example.dto.Response.DataResponse;
import com.permission.example.dto.Response.ListResponse;
import com.permission.example.dto.Response.MessageResponse;
import com.permission.example.entity.Permission;
import com.permission.example.entity.Role;
import com.permission.example.exception.DuplicateEntryException;
import com.permission.example.exception.ResourceNotFoundException;
import com.permission.example.repository.PermissionRepository;
import com.permission.example.repository.RoleRepository;
import com.permission.example.service.Impl.RoleService;
import com.permission.example.util.AppUtil;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class roleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;
    private final PermissionRepository permissionRepository;
    private final AppUtil appUtil;

    public roleServiceImpl(RoleRepository roleRepository, PermissionRepository permissionRepository, AppUtil appUtil) {
        this.roleRepository = roleRepository;
        this.permissionRepository = permissionRepository;
        this.appUtil = appUtil;
    }

    @Override
    public MessageResponse addRole(RoleDTO roleDTO){
        if(roleRepository.existsByRoleNameIgnoreCase(roleDTO.getRoleName())){
            throw new DuplicateEntryException("This role is already exists !");
        }

        Role role = new Role();
        role.setRoleName("ROLE_"+roleDTO.getRoleName().toUpperCase());
        role.setIs_deleted(false);
        role.setIs_active(true);
        role.setGuardName("WEB");
        role.setCreatedAt(LocalDate.now());
        role.setUpdatedAt(null);
        role.setPermissions(null);

        roleRepository.save(role);

        return new MessageResponse(true, HttpStatus.OK,"Role add successfully");
    }

    @Override
    public DataResponse getByRoleId(Integer roleId){
        Role role = roleRepository.findById(roleId)
                .orElseThrow(()-> new ResourceNotFoundException("Role not found !"));

        return new DataResponse(true,HttpStatus.OK,appUtil.EntityToRoleDTO(role));
    }

    @Override
    public MessageResponse addRoleWithPermission(RoleDTO roleDTO){
        Role role = roleRepository.findById(roleDTO.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found !"));

        Set<Permission> permissions = new HashSet<>();
        for(PermissionDTO permissionDTO : roleDTO.getPermissions()){
            Permission permission  = permissionRepository.findById(permissionDTO.getPermissionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Permission not found !"));
            permissions.add(permission);
        }

        role.setPermissions(permissions);
        roleRepository.save(role);

        return new MessageResponse(true,HttpStatus.OK,"Permission assign to Role successfully");
    }

    @Override
    public ListResponse getAllRole() {
        List<Role> roles = new ArrayList<>();

        for(Role role : roleRepository.findAll()){
            if(!role.getIs_deleted()){
                roles.add(role);
            }
        }

        if(roles.isEmpty()){
            throw new ResourceNotFoundException("Roles not found !");
        }
        return new ListResponse(true,HttpStatus.OK,appUtil.EntityToListRoleDTO(roles));
    }

    @Override
    public ListResponse getPermissionByRoleId(Integer roleId){
        Role role = roleRepository.findById(roleId)
                .orElseThrow(()-> new ResourceNotFoundException("Role not found !"));

        if(role.getPermissions().isEmpty()){
            throw new ResourceNotFoundException("Permissions not found !");
        }

        return new ListResponse(true,HttpStatus.OK,appUtil.EntityToListPermissionDTO(new ArrayList<>(role.getPermissions())));
    }

    @Override
    public MessageResponse update(RoleDTO roleDTO){
        Role role = roleRepository.findById(roleDTO.getRoleId())
                .orElseThrow(() -> new ResourceNotFoundException("Role not found !"));

        if(roleDTO.getRoleName() != null && roleDTO.getRoleName().isEmpty()){
            if(roleRepository.existsByRoleNameIgnoreCase(roleDTO.getRoleName())){
                throw new DuplicateEntryException("Role name already exixts !");
            }
            role.setRoleName(roleDTO.getRoleName() != null ? roleDTO.getRoleName() : null);
        }

        role.setUpdatedAt(LocalDate.now());
        roleRepository.save(role);

        return new MessageResponse(true,HttpStatus.OK,"Role updated successufully");
    }

    @Override
    public MessageResponse softDelete(Integer roleId){
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found !"));

        if(role.getIs_deleted()){
            throw new DuplicateEntryException("Role already deleted !");
        }

        role.setIs_deleted(true);
        roleRepository.save(role);

        return new MessageResponse(true,HttpStatus.OK,"Role deleted successfully");
    }

    @Override
    public ListResponse deleted() {

        List<Role> roleList = new ArrayList<>();
        for(Role role : roleRepository.findAll()){
            if(role.getIs_deleted()) {
                roleList.add(role);
            }
        }

        if(roleList.isEmpty()){
            throw new ResourceNotFoundException("Role not found !");
        }
        return new ListResponse(true,HttpStatus.OK,appUtil.EntityToListRoleDTO(roleList));
    }

    @Override
    public MessageResponse restore(Integer roleId){
        Role role = roleRepository.findById(roleId)
                .orElseThrow(() -> new ResourceNotFoundException("Role not found !"));

        if(!role.getIs_deleted()){
            throw new DuplicateEntryException("Role not deleted !");
        }

        role.setIs_deleted(false);
        roleRepository.save(role);

        return new MessageResponse(true,HttpStatus.OK,"Role restore successfully");
    }
}
