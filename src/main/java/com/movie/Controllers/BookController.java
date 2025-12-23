package com.movie.Controllers;

import com.movie.entities.Book;
import com.movie.service.BookService;
import com.movie.service.Impl.BookServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/v1/books")
public class BookController {

    private final BookService service;
    //private String name;

    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks(){
        List<Book> list = service.findAll();
        return ResponseEntity.ok(list);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBook(@PathVariable("id") Integer id){
        Book book = service.findById(id);
        return ResponseEntity.ok(book);
    }

    @PostMapping
    public ResponseEntity<Book> saveBook(@RequestBody Book book){
        Book newBook =  service.save(book);

        return ResponseEntity.ok(newBook);
    }

    /*public BookController(BookService service){
        this.service = service;
    }

    @GetMapping
    public Book getBook(){
        //service = new BookServiceImpl();
        return service.ValidAndReturn(0);
    }*/
}
