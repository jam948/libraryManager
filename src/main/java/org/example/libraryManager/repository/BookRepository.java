package org.example.libraryManager.repository;

import org.example.libraryManager.model.Book;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class BookRepository {
    private final List<Book> booksList = new ArrayList<>();

    public Book save(Book book) {
        booksList.add(book);

        return book;
    }

    public List<Book> findAll() {
        return List.copyOf(booksList);
    }

    public Optional<Book> findById(long id) {
        return booksList.stream().filter(book -> book.id() == id).findFirst();
    }

    public List<Book> findByTitleAuthor(String title, String author) {
        return  booksList.stream()
                .filter(book -> book.author().equals(author))
                .filter(book -> book.title().equals(title))
                .toList();
    }

    public Optional<Book> update(Book updatedBook) {
        for (int i = 0; i <  booksList.size(); i++) {
            if (booksList.get(i).id() == updatedBook.id()) {
                booksList.set(i, updatedBook);
                return Optional.of(updatedBook);
            }
        }

        return Optional.empty();
    }

    public boolean deleteById(long id) {
        for (int i = 0; i < booksList.size(); i++) {
            if (booksList.get(i).id() == id) {
                booksList.remove(i);
                return true;
            }
        }

        return false;
    }

    public int count() {
        return booksList.size();
    }

}
