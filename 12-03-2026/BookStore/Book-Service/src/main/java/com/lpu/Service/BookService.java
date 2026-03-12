package com.lpu.Service;



import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lpu.Entity.Book;
import com.lpu.Repository.BookRepository;

@Service
public class BookService {
	
	@Autowired
	private BookRepository repo;
	
	public Book save(Book book) {
		return repo.save(book);
	}
	
	public List<Book> allBooks(){
		return repo.findAll();
	}
	
	public Book findByid(int id) {
		return repo.findById(id).orElse(null);
	}
	
	public String deleteBook(int id) {
		repo.deleteById(id);
		return "Book deleted "+id;
	}
	
	public Book updateBook(int id,Book book) {
		Book Existingbook = repo.findById(id).get();
		Existingbook.setAuthor(book.getAuthor());
		Existingbook.setCategory(book.getCategory());
		Existingbook.setIsbn(book.getIsbn());
		Existingbook.setPrice(book.getPrice());
		Existingbook.setQuantity(book.getQuantity());
		Existingbook.setTitle(book.getTitle());
		
		repo.save(Existingbook);
		return Existingbook;
	}
	
}
