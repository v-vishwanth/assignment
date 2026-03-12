package com.lpu.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lpu.Entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer>{

}
