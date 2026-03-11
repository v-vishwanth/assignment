package com.lpu.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lpu.entity.paymententity;

public interface paymentrepository extends JpaRepository<paymententity, Integer> {

}
