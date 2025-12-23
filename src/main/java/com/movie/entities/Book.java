package com.movie.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Book {

    @Id
    private Integer idBook;

    @Column(name = "book_title", length = 50, nullable = false)
    private String tittle;

    @Column(nullable = false)
    private boolean enabled;

}
