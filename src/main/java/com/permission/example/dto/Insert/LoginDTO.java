package com.permission.example.dto.Insert;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class LoginDTO {

    // Email: Required, valid format
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    // Validate password: not null, not blank, within length
    @NotBlank(message = "Password cannot be blank") // Covers @NotNull and empty/whitespace
    private String password;
}