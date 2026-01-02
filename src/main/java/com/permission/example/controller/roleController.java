package com.permission.example.controller;


import com.permission.example.dto.Role.RoleDTO;
import com.permission.example.dto.Response.DataResponse;
import com.permission.example.dto.Response.ListResponse;
import com.permission.example.dto.Response.MessageResponse;
import com.permission.example.service.Impl.RoleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/role")
public class roleController {

    private final RoleService roleService;

    public roleController(RoleService roleService) {
        this.roleService = roleService;
    }

    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/add")
    public ResponseEntity<MessageResponse> createRole(@Valid @RequestBody RoleDTO roleDTO){
        return new ResponseEntity<>(roleService.addRole(roleDTO),HttpStatus.OK);
    }

    // Get role by ID
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/{roleId}")
    public ResponseEntity<DataResponse> getRoleById(@PathVariable Integer roleId) {
        return new ResponseEntity<>(roleService.getByRoleId(roleId), HttpStatus.OK);
    }

    // Assign permissions to a role
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/assign-permissions")
    public ResponseEntity<MessageResponse> assignPermissionsToRole(@Valid @RequestBody RoleDTO roleDTO) {
        return new ResponseEntity<>(roleService.addRoleWithPermission(roleDTO), HttpStatus.OK);
    }

    // Get all roles
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/all")
    public ResponseEntity<ListResponse> getAllRole() {
        return new ResponseEntity<>(roleService.getAllRole(), HttpStatus.OK);
    }

    // Get permissions by role ID
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @GetMapping("/permissions/{roleId}")
    public ResponseEntity<ListResponse> getPermissionsByRoleId(@PathVariable Integer roleId) {
        return new ResponseEntity<>(roleService.getPermissionByRoleId(roleId), HttpStatus.OK);
    }

    // Update role
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/update")
    public ResponseEntity<MessageResponse> update(@Valid @RequestBody RoleDTO roleDTO) {
        return new ResponseEntity<>(roleService.update(roleDTO), HttpStatus.OK);
    }

    // Soft delete role
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @DeleteMapping("/softDelete/{roleId}")
    public ResponseEntity<MessageResponse> softDelete(@PathVariable Integer roleId) {
        return new ResponseEntity<>(roleService.softDelete(roleId), HttpStatus.OK);
    }

    // Restore deleted role
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/restore/{roleId}")
    public ResponseEntity<MessageResponse> restore(@PathVariable Integer roleId) {
        return new ResponseEntity<>(roleService.restore(roleId), HttpStatus.OK);
    }

    // Deleted Role
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/deleted")
    public ResponseEntity<ListResponse> deleted(){
        return new ResponseEntity<>(roleService.deleted(), HttpStatus.OK);
    }
}
