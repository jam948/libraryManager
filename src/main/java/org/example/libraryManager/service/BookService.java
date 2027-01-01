package org.example.libraryManager.service;

import org.example.libraryManager.dto.CreateBookRequest;
import org.example.libraryManager.dto.UpdateBookRequest;
import org.example.libraryManager.exception.BookHasLoanHistoryException;
import org.example.libraryManager.exception.BookNotFoundException;
import org.example.libraryManager.exception.YearMismatchException;
import org.example.libraryManager.model.Book;
import org.example.libraryManager.model.Loan;
import org.example.libraryManager.repository.BookRepository;
import org.example.libraryManager.repository.LoanRepository;
import org.springframework.stereotype.Service;

import java.time.Year;
import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;
    private final LoanRepository loanRepository;

    private long nextId = 1;

    public BookService(BookRepository bookRepository, LoanRepository loanRepository) {
        this.bookRepository = bookRepository;
        this.loanRepository = loanRepository;
    }

    public Book create(CreateBookRequest request) {
        checkPublicationYear(request.publicationYear());

        Book book = new Book(nextId++, request.title(), request.author(), request.genre(), request.publicationYear());

        return bookRepository.save(book);
    }

    public List<Book> findAll() {
        return bookRepository.findAll();
    }

    public Book findById(long id) {
        return bookRepository.findById(id).orElseThrow(() -> new BookNotFoundException("Книги " + id + " не существует!"));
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

        return bookRepository.update(updated).orElseThrow(() -> new BookNotFoundException("Книги " + id + " не существует!"));
    }

    public void delete(long id) {
        findById(id);
        List<Loan> loans = loanRepository.findByBookId(id);

        if (!loans.isEmpty()) {
            throw new BookHasLoanHistoryException("Книгу " + id + " невозможно удалить, потому что она имеет историю выдач");
        }

        if (!bookRepository.deleteById(id)) {
            throw new BookNotFoundException("Книги " + id + " не существует!");
        }
    }

    public List<Book> findByTitleAuthor(String title, String author) {

        return bookRepository.findByTitleAuthor(title, author);
    }

    public boolean isAvailable(long bookId) {
        findById(bookId);

        return !loanRepository.hasActiveLoan(bookId);
    }

    private void checkPublicationYear(int publicationYear) {
        if (publicationYear > Year.now().getValue()) {
            throw new YearMismatchException("Год выпуска книги выше текущего года!");
        }
    }
}
