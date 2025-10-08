package com.qsp.Springboot_foodapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.qsp.Springboot_foodapp.dto.Item;

public interface ItemRepo extends JpaRepository<Item, Integer>{

}
