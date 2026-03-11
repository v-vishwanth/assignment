package com.lpu.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.entity.paymententity;
import com.lpu.repository.paymentrepository;

@Service
public class paymentService {
	
	@Autowired
	private paymentrepository repo;
	
	public paymententity save(paymententity p) {
		return repo.save(p);
	}
	
	public paymententity get(int id) {
		return repo.findById(id).orElse(null);
	}
}
