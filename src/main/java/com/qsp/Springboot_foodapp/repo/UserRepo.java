package com.qsp.Springboot_foodapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qsp.Springboot_foodapp.dto.User;

public interface UserRepo extends JpaRepository<User, Integer>{

}
