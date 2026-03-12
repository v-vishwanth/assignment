package com.lpu.Controller;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.lpu.Entity.Book;
import com.lpu.Service.BookService;

@RequestMapping("/api")
@RestController
public class BookController {
	
	@Autowired
	private BookService service;
	
	@PostMapping("/books")
	public ResponseEntity<Book> saveBook(@RequestBody Book book) {
		return ResponseEntity.status(HttpStatus.OK).body(service.save(book));
	}
	
	@GetMapping("/books")
	public ResponseEntity<List<Book>> finnAllBooks(){
		return ResponseEntity.status(HttpStatus.OK).body(service.allBooks());
	}
	
	@GetMapping("/books/{id}")
	public ResponseEntity<Book> findBookById(@PathVariable int id) {
		return ResponseEntity.status(HttpStatus.OK).body(service.findByid(id));
	}
	
	@DeleteMapping("/books/{id}")
	public String DeleteBookById(@PathVariable int id) {
		return service.deleteBook(id);
	}
	
	@PutMapping("/books/{id}")
	public ResponseEntity<Book> UpdateBookById(@PathVariable int id,@RequestBody Book book){
		return ResponseEntity.status(HttpStatus.OK).body(service.updateBook(id, book));
	}
	
	
	
	
}
