package com.permission.example.service;


import com.permission.example.dto.Permission.PermissionDTO;
import com.permission.example.dto.Response.DataResponse;
import com.permission.example.dto.Response.ListResponse;
import com.permission.example.dto.Response.MessageResponse;
import com.permission.example.entity.Permission;
import com.permission.example.exception.DuplicateEntryException;
import com.permission.example.exception.ResourceIncorrectException;
import com.permission.example.exception.ResourceNotFoundException;
import com.permission.example.repository.PermissionRepository;
import com.permission.example.service.Impl.PermissionService;
import com.permission.example.util.AppUtil;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class permissionServiceImpl implements PermissionService {

    private final PermissionRepository permissionRepository;
    private final AppUtil appUtil;

    public permissionServiceImpl(PermissionRepository permissionRepository, AppUtil appUtil) {
        this.permissionRepository = permissionRepository;
        this.appUtil = appUtil;
    }

    @Override
    public MessageResponse addPermission(PermissionDTO permissionDTO){
           if(permissionRepository.existsByPermissionNameIgnoreCase(permissionDTO.getPermissionName())){
               throw new DuplicateEntryException("This permission is available !");
           }

           Permission permission = new Permission();
           permission.setPermissionName(permissionDTO.getPermissionName());
           permission.setIs_deleted(false);
           permissionRepository.save(permission);

           return new MessageResponse(true, HttpStatus.OK,"Permission add succesfully");
    }

    @Override
    public MessageResponse updatePermission(PermissionDTO permissionDTO){
        Permission permission = permissionRepository.findById(permissionDTO.getPermissionId())
                .orElseThrow(()-> new ResourceNotFoundException("Permission not found !"));

        if(permission.getIs_deleted()){
            throw new ResourceIncorrectException("This permission is deleted !");
        }

        if(permissionDTO != null && !permissionDTO.getPermissionName().isEmpty()) {
            if (permissionRepository.existsByPermissionNameIgnoreCase(permissionDTO.getPermissionName())) {
                throw new DuplicateEntryException("Permission name is exists !");
            }

            permission.setPermissionName(permissionDTO.getPermissionName());
        }

        permissionRepository.save(permission);

        return new MessageResponse(true,HttpStatus.OK,"Permission updated successfully");
    }

    @Override
    public DataResponse getPermissionById(Integer permissionId){
        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(()-> new ResourceNotFoundException("Permission not found !"));

        return new DataResponse(true,HttpStatus.OK,appUtil.EntityToPermissionDTO(permission));
    }

    @Override
    public ListResponse getAllPermission(){
        List<Permission> permissions = new ArrayList<>();

        for(Permission permission : permissionRepository.findAll()){
            if(!permission.getIs_deleted()){
                permissions.add(permission);
            }
        }

        if(permissions.isEmpty()){
            throw new ResourceNotFoundException("Permissions not found !");
        }

        return new ListResponse(true,HttpStatus.OK,appUtil.EntityToListPermissionDTO(permissions));
    }

    @Override
    public MessageResponse restore(Integer permissionId){
        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(()-> new ResourceNotFoundException("Permission not found !"));

        if(!permission.getIs_deleted()){
            throw new ResourceIncorrectException("Permission not deleted !");
        }

        permission.setIs_deleted(false);
        permissionRepository.save(permission);

        return new MessageResponse(true,HttpStatus.OK,"Permission restore successfully !");
    }

    @Override
    public MessageResponse softDelete (Integer permissionId){
        Permission permission = permissionRepository.findById(permissionId)
                .orElseThrow(()-> new ResourceNotFoundException("Permission not found !"));

        if(permission.getIs_deleted()){
            throw new ResourceIncorrectException("Permission already deleted !");
        }

        permission.setIs_deleted(true);
        permissionRepository.save(permission);

        return new MessageResponse(true,HttpStatus.OK,"Permission deleted successfully !");
    }

    @Override
    public ListResponse deleted() {

        List<Permission> permissionList = new ArrayList<>();
        for(Permission permission : permissionRepository.findAll()){
            if(permission.getIs_deleted()) {
                permissionList.add(permission);
            }
        }

        if(permissionList.isEmpty()){
            throw new ResourceNotFoundException("Permission not found !");
        }
        return new ListResponse(true,HttpStatus.OK,appUtil.EntityToListPermissionDTO(permissionList));
    }
}
