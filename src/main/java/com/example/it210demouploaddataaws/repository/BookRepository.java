package com.example.it210demouploaddataaws.repository;

import com.example.it210demouploaddataaws.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {

    //cach 1: su dung method querry
    Page<Book> findAllByTitleContainsOrAuthorContains(String title, String author,Pageable pageable);
    // cach 2: su dung @Querry
    @Query("""
    select b from Book b
        where b.title like concat('%',:search, '%') 
            or b.author like concat('%',:search, '%') 
    """)
    Page<Book> getAllBookSearchWithPagination(@Param("search") String search, Pageable pageable);
}
