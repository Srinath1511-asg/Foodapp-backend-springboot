package com.qsp.Springboot_foodapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qsp.Springboot_foodapp.dto.Menu;

public interface MenuRepo extends JpaRepository<Menu, Integer>{

}
