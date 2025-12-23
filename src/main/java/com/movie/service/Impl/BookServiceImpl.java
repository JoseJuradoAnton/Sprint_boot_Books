package com.movie.service.Impl;

import com.movie.entities.Book;
import com.movie.repositories.BookRepo;
import com.movie.repositories.BookRepoImpl;
import com.movie.service.BookService;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepo repo;

    @Override
    public Book save(Book book) {
        return repo.save(book);
    }

    @Override
    public Book update(Integer id, Book book) {
        book.setIdBook(id);
        return repo.save(book);
    }

    @Override
    public List<Book> findAll() {
        return repo.findAll();
    }

    @Override
    public Book findById(Integer id) {
        return repo.findById(id).orElse(new Book(999,"Default",false));
    }

    @Override
    public void delete(Integer id) {
        repo.deleteById(id);

    }

   /*public BookServiceImpl(BookRepo repo){
        this.repo = repo;
    }

    @Override
    public Book ValidAndReturn(int id) {
        //repo = new BookRepoImpl();
        if (id > 0){
            return repo.getBookById(id);
        }else {
            return new Book(0,"NO TITLE",false);
        }
    }*/
}
