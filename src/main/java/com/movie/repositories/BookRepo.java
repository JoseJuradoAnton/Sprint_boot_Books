package com.movie.repositories;

import com.movie.entities.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepo extends JpaRepository<Book, Integer> {

    //Book getBookById(int id);
}
