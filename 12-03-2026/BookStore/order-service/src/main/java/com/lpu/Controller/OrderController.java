package com.lpu.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.Entity.Order;
import com.lpu.Service.OrderService;

@RequestMapping("/api")
@RestController
public class OrderController {
	
	@Autowired
	private OrderService service;
	
	@PostMapping("/orders")
	public ResponseEntity<Order> placeOrder(@RequestBody Order order){
		Order save = service.placeOrder(order);
		return ResponseEntity.status(HttpStatus.CREATED).body(save);
	}
	
	@GetMapping("/orders")
	public ResponseEntity<List<Order>> getAllOrders(){
		return ResponseEntity.status(HttpStatus.OK).body(service.getAllOrders());
	}
	
	@GetMapping("/orders/{id}")
	public ResponseEntity<Order> FindOrderById(@PathVariable long id){
		return ResponseEntity.status(HttpStatus.OK).body(service.findById(id));
	}
	
	@PutMapping("/orders/{id}")
	public ResponseEntity<Order> UpdateOrderStatus(@PathVariable long id,@RequestBody Order order){
		return ResponseEntity.status(HttpStatus.OK).body(service.updateOrderStatus(id, order.getStatus()));
	}
	
	@DeleteMapping("/orders/{id}")
	public ResponseEntity<String> DeleteOrderById(@PathVariable long id){
		return ResponseEntity.status(HttpStatus.OK).body(service.deleteOrder(id));
	}
}
