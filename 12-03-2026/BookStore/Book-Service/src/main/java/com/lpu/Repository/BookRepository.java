package com.lpu.Repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.lpu.Entity.Book;

public interface BookRepository extends JpaRepository<Book, Integer>{

}
