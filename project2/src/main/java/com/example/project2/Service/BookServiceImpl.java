package com.example.project2.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.project2.DTO.BookDTO;
import com.example.project2.Exception.ResourceNotFoundException;
import com.example.project2.Model.Book;
import com.example.project2.Repository.BookRepo;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepo bookRepo;

    public BookServiceImpl(BookRepo bookRepo) {
        this.bookRepo = bookRepo;
    }

    @Override
    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    @Override
    public Book getBookById(Long id) {
        return bookRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + id));
    }

    @Override
    public Book createBook(Book book) {
        if (bookRepo.existsByIsbn(book.getIsbn())) {
            throw new IllegalArgumentException("ISBN already exists: " + book.getIsbn());
        }
        return bookRepo.save(book);
    }

    @Override
    public Book updateBook(Long id, Book book) {
        Book existing = bookRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + id));

        existing.setAuthor(book.getAuthor());
        existing.setIsbn(book.getIsbn());
        existing.setQuantity(book.getQuantity());
        existing.setTitle(book.getTitle());

        return bookRepo.save(existing);
    }

    @Override
    public void deleteBook(Long id) {

        Book existing = bookRepo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Book not found: " + id));
        bookRepo.delete(existing);
    }
}