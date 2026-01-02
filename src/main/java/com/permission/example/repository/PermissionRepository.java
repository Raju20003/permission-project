package com.permission.example.repository;

import com.permission.example.entity.Permission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PermissionRepository extends JpaRepository<Permission,Integer> {
    Boolean existsByPermissionNameIgnoreCase(String permissionName);

}
