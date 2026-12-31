package org.example.libraryManager.service;

import org.example.libraryManager.dto.CreateBookRequest;
import org.example.libraryManager.model.Book;
import org.example.libraryManager.repository.BookRepository;

import java.time.Year;

public class BookService {
    private final BookRepository repository;

    private long nextId = 1;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Book create(CreateBookRequest request) {

        Book book = new Book(nextId++, request.title(), request.author(), request.genre(), request.publicationYear());

        return repository.save(book);
    }
}
