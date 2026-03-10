package com.example.project2.Service;

import java.util.List;

import com.example.project2.DTO.BookDTO;
import com.example.project2.Model.Book;


public interface BookService {
    List<Book> getAllBooks();
    Book getBookById(Long id);
    Book createBook(Book book);
    Book updateBook(Long id, Book book);
    void deleteBook(Long id);
}