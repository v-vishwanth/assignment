package com.lpu.Controller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowire;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.lpu.Repository.userRepository;
import com.lpu.entity.product;
import com.lpu.entity.usersEntity;
import com.lpu.service.feignInterface;
import com.lpu.service.userService;

@RequestMapping("/users")
@RestController
public class userController {

	
	@Autowired
	private userService service;
	
	@PostMapping("/save")
	public usersEntity register(@RequestBody usersEntity user) {
		return service.save(user);
	}
	
	@GetMapping("/getuser/{id}")
	public usersEntity getuserById(@PathVariable int id) {
		return service.getUser(id);
	}
	
	@GetMapping("/test")
	public void test() {
		System.err.print("message injwkd");
	}
	
	@GetMapping("/getdata")
	public ResponseEntity<String> getDataFromProduct(){
		String url = "http://localhost:8888/PRODUCT/products/getdata";
//		String url = "http://loaclhost:8082/products/getdata";
		RestTemplate templete = new RestTemplate();
		ResponseEntity<String> response=templete.exchange(url, HttpMethod.GET, null, String.class);
		return response;
	}
	
	@GetMapping("/getproduct/{id}")
	public product getproduct(@PathVariable int id) {
		String url = "http://localhost:8888/PRODUCT/products/getproduct/"+id;//through api
//		String url = "http://localhost:8082/products/getproduct/"+id;
		RestTemplate templete = new RestTemplate();
		return templete.getForObject(url,product.class);
	}
	
	@PostMapping("/saveproduct")
	public product saveproduct(@RequestBody product p) {
		String url = "http://localhost:8082/products/save";
		 RestTemplate template = new RestTemplate();
		 return template.postForObject(url, p, product.class);
	}
	
	@GetMapping("/findall")
	public List<product> findall(){
		String url = "http://localhost:8082/products/findall";
		RestTemplate templete = new RestTemplate();
		product[] p = templete.getForObject(url, product[].class);
		return Arrays.asList(p);
	}
	
	@Autowired
	feignInterface fInterface;
	@GetMapping("/getdataProduct")
	public String getproducts() {
		return fInterface.senddatatouser();
	}
	
	@PostMapping("/savefeign")
	public product savefeign(@RequestBody product p) {
		return fInterface.register(p);
	}
	
	@GetMapping("/findallfeign")
	public List<product> findallfeign(){
		return fInterface.findall();
	}
	
}
