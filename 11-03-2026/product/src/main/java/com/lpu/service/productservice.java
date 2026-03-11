package com.lpu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.entity.product;
import com.lpu.repository.productrepository;

@Service
public class productservice {
	
	@Autowired
	private productrepository repo;
	
	public product save(product p) {
		return repo.save(p);
	}
	
	public product getproduct(int id) {
		return repo.findById(id).orElse(null);
	}
}
