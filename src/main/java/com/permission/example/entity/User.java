package com.permission.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.util.Collection;
import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name="users")
public class User implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;

    private String fullName;

    private String email;

    private String mobileNo;

    private String password;

    private String pwd;

    @Length(max = 1024)
    private String authToken;

    @Column(name = "is_deleted")
    private Boolean is_deleted;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "role_id") // This column will store the foreign key
    private Role role;

    @Column(name = "created_at")
    private LocalDate createdAt;

    @Column(name = "updated_at")
    private LocalDate updatedAt;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        Set<GrantedAuthority> authorities = new HashSet<>();

        if (role != null) {
            String roleName = role.getRoleName();
            if (roleName != null) {
                authorities.add(new SimpleGrantedAuthority(roleName));
            }

            if (role.getPermissions() != null) {
                for (Permission permission : role.getPermissions()) {
                    if (permission != null) {
                        String permissionName = permission.getPermissionName();
                        if (permissionName != null) {
                            authorities.add(new SimpleGrantedAuthority(permissionName));
                        }
                    }
                }
            }
        }
        return authorities;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public String getUsername(){
        return this.email;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return !this.is_deleted;
    }
}
