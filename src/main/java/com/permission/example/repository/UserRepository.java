package com.permission.example.repository;

import com.permission.example.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Integer> {

    User findByEmailIgnoreCase(String username);
    User findByAuthToken(String authToken);
    User findByEmail(String email);
    Boolean existsByEmail(String email);
    Boolean existsByMobileNo(String mobileNo);
}
