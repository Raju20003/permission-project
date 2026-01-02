package com.permission.example.dto.Permission;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PermissionDTO {
    private Integer permissionId;

    @NotNull(message = "Permission name is not be null")
    @NotEmpty(message = "Permission name is not be empty")
    private String permissionName;
}
