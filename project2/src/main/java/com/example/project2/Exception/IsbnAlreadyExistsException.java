package com.example.project2.Exception;

public class IsbnAlreadyExistsException extends RuntimeException {

    public IsbnAlreadyExistsException(String isbn) {
        super("Book with ISBN already exists: " + isbn);
    }

}
