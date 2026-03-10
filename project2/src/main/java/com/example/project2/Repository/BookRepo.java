package com.example.project2.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.example.project2.Model.Book;

@Repository
public interface BookRepo extends JpaRepository<Book, Long> {

    boolean existsByIsbn(String isbn);
}
