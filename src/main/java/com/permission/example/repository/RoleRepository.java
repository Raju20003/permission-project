package com.permission.example.repository;

import com.permission.example.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoleRepository extends JpaRepository<Role,Integer> {
    Boolean existsByRoleNameIgnoreCase(String roleName);

}
