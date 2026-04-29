package com.example.it210demouploaddataaws.service;

import com.example.it210demouploaddataaws.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;


import java.util.Optional;

public interface IBookService {
    Page<Book> findAll (Pageable pageable, String search);
    Book save(Book book);
    Optional<Book> findById(Long id);
    void delete(Long id);
}
