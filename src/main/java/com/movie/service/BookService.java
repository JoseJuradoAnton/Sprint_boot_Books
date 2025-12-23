package com.movie.service;

import com.movie.entities.Book;
import org.springframework.stereotype.Service;

import java.util.List;

//@Service
public interface BookService {
   // Book ValidAndReturn(int id);
    Book save(Book book);
    Book update(Integer id, Book book);
    List<Book>findAll();
    Book findById(Integer id);
    void delete(Integer id);
}
