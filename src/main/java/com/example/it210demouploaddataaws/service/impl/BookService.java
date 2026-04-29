package com.example.it210demouploaddataaws.service.impl;

import com.example.it210demouploaddataaws.model.Book;
import com.example.it210demouploaddataaws.repository.BookRepository;
import com.example.it210demouploaddataaws.service.IBookService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;


import java.util.Optional;

@Service
@RequiredArgsConstructor
public class BookService implements IBookService {
    private final BookRepository repo;


    @Override
    public Page<Book> findAll(Pageable pageable, String search) {
         if(search == null || search.isEmpty()){
            return repo.findAll(pageable);
        }

        return repo.getAllBookSearchWithPagination(search ,pageable);
    }

    @Override
    public Book save(Book book) {
        return repo.save(book);
    }

    @Override
    public Optional<Book> findById(Long id) {
        return Optional.empty();
    }

    @Override
    public void delete(Long id) {

    }
}
