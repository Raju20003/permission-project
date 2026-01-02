package com.permission.example.dto.User;

import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDTO {

    public Integer userId;

    @NotEmpty(message = "Email is required")
    public String email;

    @NotEmpty(message = "Password is required")
    public String password;

    public String phoneNumber;

    public String fullName;

    public Integer roleId;
}
