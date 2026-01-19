package com.example.recipetproject.Repository;

import com.example.recipetproject.model.Response;
import com.example.recipetproject.model.User1;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.security.core.userdetails.UserDetails;

public interface UserRepository extends JpaRepository<User1,Integer> {
    UserDetails findByEmail(String email);
}
