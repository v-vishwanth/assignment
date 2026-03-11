package com.lpu.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lpu.entity.product;

public interface productrepository extends JpaRepository<product, Integer> {

}
