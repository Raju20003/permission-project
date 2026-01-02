package com.permission.example.controller;

import com.permission.example.dto.Permission.PermissionDTO;
import com.permission.example.dto.Response.DataResponse;
import com.permission.example.dto.Response.ListResponse;
import com.permission.example.dto.Response.MessageResponse;
import com.permission.example.service.Impl.PermissionService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/permission")
public class permissionController {

    private final PermissionService permissionService;

    public permissionController(PermissionService permissionService) {
        this.permissionService = permissionService;
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/add")
    public ResponseEntity<MessageResponse> addPermission(@Valid @RequestBody PermissionDTO permissionDTO){
        return new ResponseEntity(permissionService.addPermission(permissionDTO), HttpStatus.OK);
    }

    // 2. Update Permission
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/update")
    public ResponseEntity<MessageResponse> update(@Valid @RequestBody PermissionDTO permissionDTO){
        return new ResponseEntity<>(permissionService.updatePermission(permissionDTO), HttpStatus.OK);
    }

    // 3. Get Permission by ID
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/{permissionId}")
    public ResponseEntity<DataResponse> getPermissionById(@Valid @PathVariable Integer permissionId){
        return new ResponseEntity<>(permissionService.getPermissionById(permissionId), HttpStatus.OK);
    }

    // 4. Get All Permissions (excluding soft-deleted ones)
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/all")
    public ResponseEntity<ListResponse> getAllPermission(){
        return new ResponseEntity<>(permissionService.getAllPermission(), HttpStatus.OK);
    }

    // 5. Soft Delete Permission
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/softDelete/{permissionId}")
    public ResponseEntity<MessageResponse> softDelete(@Valid @PathVariable Integer permissionId){
        return new ResponseEntity<>(permissionService.softDelete(permissionId), HttpStatus.OK);
    }

    // 6. Restore Permission
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/restore/{permissionId}")
    public ResponseEntity<MessageResponse> restore(@Valid @PathVariable Integer permissionId){
        return new ResponseEntity<>(permissionService.restore(permissionId), HttpStatus.OK);
    }

    // 7. Deleted Permission
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/deleted")
    public ResponseEntity<ListResponse> deleted(){
        return new ResponseEntity<>(permissionService.deleted(), HttpStatus.OK);
    }
}
