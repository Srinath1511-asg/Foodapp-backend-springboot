package com.qsp.Springboot_foodapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qsp.Springboot_foodapp.dto.Foodorder;

public interface FoodorderRepo extends JpaRepository<Foodorder, Integer>{

}
