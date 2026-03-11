package com.lpu.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lpu.entity.usersEntity;

public interface userRepository extends JpaRepository<usersEntity, Integer> {

}
