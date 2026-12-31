package org.example.libraryManager.dto;

import org.example.libraryManager.model.Book;
import org.example.libraryManager.model.Genre;

public record BookResponse(
        long id,
        String title,
        String author,
        Genre genre,
        int publicationYear,
        boolean available
) {
    public static BookResponse from(Book book, boolean available) {
        return new BookResponse(
                book.id(),
                book.title(),
                book.author(),
                book.genre(),
                book.publicationYear(),
                available
        );
    }

}
