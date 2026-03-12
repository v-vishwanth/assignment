package com.lpu.Service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.Entity.BookDTO;
import com.lpu.Entity.Order;
import com.lpu.Repository.OrderRepository;
import com.netflix.discovery.converters.Auto;

@Service
public class OrderService {
	
	@Autowired
	private OrderRepository repo;
	
	@Autowired
	private BookClientFeignClient feign;
	
	public Order placeOrder(Order order) {
		BookDTO book = feign.getBookById(order.getBookId());
		
		Double total = book.getPrice() * order.getQuantity();
        order.setTotalPrice(total);

        order.setStatus("PLACED");
        order.setOrderDate(LocalDate.now());
        return repo.save(order);
	}
	
	public List<Order> getAllOrders(){
		return repo.findAll();
	}
	
	public Order findById(long id) {
		return repo.findById((int) id).get();
	}
	
	public Order updateOrderStatus(long id,String status) {
		Order order = repo.findById((int) id).get();
		order.setStatus(status);
		return repo.save(order);
	}
	
	public String deleteOrder(long id) {
		repo.deleteById((int) id);
		return "Order deleted "+id;
	}
	
		
	
}
