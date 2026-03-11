package com.lpu.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.entity.product;
import com.lpu.repository.productrepository;
import com.lpu.service.productservice;

@RequestMapping("/products")
@RestController
public class productcontroller {
	
	@Autowired
	private productservice service;
	@Autowired
	private productrepository repo;
	
	@PostMapping("/save")
	public product register(@RequestBody product p) {
		return service.save(p);
	}
	
	@GetMapping("/getproduct/{id}")
	public product getprodyctByid(@PathVariable int id) {
		return service.getproduct(id);
	}
	
	@GetMapping("/getdata")
	public String senddatatouser() {
		return "data from product send to user";
	}
	
	@GetMapping("/findall")
	public List<product> findall(){
		return repo.findAll();
	}
	
	
	
}
