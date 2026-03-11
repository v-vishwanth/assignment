package com.lpu.service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.lpu.entity.product;

@FeignClient("PRODUCT")//instance name(Eureka)
public interface feignInterface {
	
	@GetMapping("/products/getdata")
	public String senddatatouser();
	
	@PostMapping("products/save")
	public product register(@RequestBody product p);
	
	@GetMapping("products/findall")
	public List<product> findall();
}
