package com.lpu.Service;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.lpu.Entity.BookDTO;

@FeignClient("BOOK-SERVICE")
public interface BookClientFeignClient {
	
	@GetMapping("/api/books/{id}")
    public BookDTO getBookById(@PathVariable("id") Long id);
	
	@GetMapping("/api/books")
	public List<BookDTO> finnAllBooks();
	
	@PostMapping("/books")
	public BookDTO saveBook();
	
	@PutMapping("/api/books/{id}")
    public BookDTO updateBook(@PathVariable("id") Long id, @RequestBody BookDTO book);
	
	@DeleteMapping("/api/books/{id}")
    public void deleteBook(@PathVariable("id") Long id);
	
}
