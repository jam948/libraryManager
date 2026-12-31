package org.example.libraryManager.repository;

import org.example.libraryManager.model.Book;
import org.example.libraryManager.model.Loan;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class LoanRepository {
    private final List<Loan> loanList = new ArrayList<>();

}
