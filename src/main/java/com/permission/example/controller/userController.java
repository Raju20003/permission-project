package com.permission.example.controller;

import com.permission.example.dto.Response.HttpResponse;
import com.permission.example.dto.User.UserDTO;
import com.permission.example.dto.Response.DataResponse;
import com.permission.example.dto.Response.ListResponse;
import com.permission.example.dto.Response.MessageResponse;
import com.permission.example.service.Impl.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class userController {

    private final UserService userService;

    public userController(UserService userService) {
        this.userService = userService;
    }

    // Add a new user
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PostMapping("/add")
    public ResponseEntity<MessageResponse> addUser(@Valid @RequestBody UserDTO userDTO) {
        return new ResponseEntity(userService.addUser(userDTO), HttpStatus.OK);
    }

    // Get user by ID
    @PreAuthorize("hasAuthority('USER_SELECT') or hasRole('ROLE_ADMIN')")
    @GetMapping("/{userId}")
    public ResponseEntity<DataResponse> getUserById(@PathVariable Integer userId) {
        return new ResponseEntity(userService.getByUserId(userId),HttpStatus.OK);
    }

    // Get all active users
    @PreAuthorize("hasAuthority('USER_SELECT') or hasRole('ROLE_ADMIN')")
    @GetMapping("/all")
    public ResponseEntity<ListResponse> getAllUsers() {
        return new ResponseEntity(userService.getAllUser(),HttpStatus.OK);
    }

    // Update user
    @PreAuthorize("hasAuthority('USER_UPDATE') or hasRole('ROLE_ADMIN')")
    @PutMapping("/update")
    public ResponseEntity<MessageResponse> updateUser(@Valid @RequestBody UserDTO userDTO) {
        return new ResponseEntity(userService.update(userDTO),HttpStatus.OK);
    }

    // Soft delete user
    @PreAuthorize("hasAuthority('USER_DELETE') or hasRole('ROLE_ADMIN')")
    @PutMapping("/softDelete/{userId}")
    public ResponseEntity<MessageResponse> deleteUser(@PathVariable Integer userId) {
        return new ResponseEntity(userService.softDelete(userId),HttpStatus.OK);
    }

    // Restore deleted user
    @PreAuthorize("hasRole('ROLE_ADMIN')")
    @PutMapping("/restore/{userId}")
    public ResponseEntity<MessageResponse> restoreUser(@PathVariable Integer userId) {
        return new ResponseEntity(userService.restore(userId),HttpStatus.OK);
    }

    // Get all deleted users
    @PreAuthorize("hasAuthority('USER_SELECT') or hasRole('ROLE_ADMIN')")
    @GetMapping("/deleted")
    public ResponseEntity<ListResponse> getDeletedUsers() {
        return new ResponseEntity(userService.deleted(),HttpStatus.OK);
    }

    @GetMapping
    public ResponseEntity<HttpResponse> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "userId") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            @RequestParam(required = false) String search,
            @RequestParam(defaultValue = "false") boolean isDeleted,
            @RequestParam(defaultValue = "true") boolean isActive
    ) {
        return new ResponseEntity(userService.getAllUsersResponse(page, size, sortBy, sortDir, search, isDeleted, isActive),HttpStatus.OK);
    }


}
