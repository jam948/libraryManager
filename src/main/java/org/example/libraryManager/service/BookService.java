package org.example.libraryManager.service;

import org.example.libraryManager.dto.CreateBookRequest;
import org.example.libraryManager.dto.UpdateBookRequest;
import org.example.libraryManager.exception.BookNotFoundException;
import org.example.libraryManager.exception.YearMismatchException;
import org.example.libraryManager.model.Book;
import org.example.libraryManager.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;

@Service
public class BookService {
    private final BookRepository repository;

    private long nextId = 1;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public Book create(CreateBookRequest request) {
        checkPublicationYear(request.publicationYear());

        Book book = new Book(nextId++, request.title(), request.author(), request.genre(), request.publicationYear());

        return repository.save(book);
    }

    public List<Book> findAll() {
        return repository.findAll();
    }

    public Book findById(long id) {
        return repository.findById(id).orElseThrow(() -> new BookNotFoundException("Книги " + id + " не существует!"));
    }

    public Book update(long id, UpdateBookRequest request) {
        checkPublicationYear(request.publicationYear());

        Book updated = new Book(
                id,
                request.title(),
                request.author(),
                request.genre(),
                request.publicationYear()
        );

        return repository.update(updated).orElseThrow(() -> new BookNotFoundException("Книги " + id + " не существует!"));
    }

    public void delete(long id) {
        if (!repository.deleteById(id)) {
            throw new BookNotFoundException("Книги " + id + " не существует!");
        }
    }

    public List<Book> findByTitleAuthor(String title, String author) {

        return repository.findByTitleAuthor(title, author);
    }

    private void checkPublicationYear(int publicationYear) {
        if (publicationYear > Year.now().getValue()) {
            throw new YearMismatchException("Год выпуска книги выше текущего года!");
        }
    }
}
