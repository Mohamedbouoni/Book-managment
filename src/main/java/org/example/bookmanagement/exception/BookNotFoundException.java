package org.example.bookmanagement.exception;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(String category) {
        super("Book with category '" + category + "' does not exist");
    }
}
