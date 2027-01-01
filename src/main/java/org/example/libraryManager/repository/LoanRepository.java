package org.example.libraryManager.repository;

import org.example.libraryManager.model.Loan;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class LoanRepository {
    private final List<Loan> loanList = new ArrayList<>();

    public Loan save(Loan loan) {
        loanList.add(loan);

        return loan;
    }


    public List<Loan> findAll() {
        return List.copyOf(loanList);
    }

    public Optional<Loan> findById(long id) {
        return loanList.stream()
                .filter(loan -> loan.id() == id)
                .findFirst();
    }

    public List<Loan> findByBookId(long bookId) {
        return loanList.stream()
                .filter(loan -> loan.bookId() == bookId)
                .toList();
    }

    public boolean hasActiveLoan(long bookId) {
        return loanList.stream()
                .filter(loan1 -> loan1.bookId() == bookId)
                .anyMatch(loan1 -> loan1.returnDate() == null);
    }

    public Optional<Loan> update(Loan updatedLoan) {
        long loanId = updatedLoan.id();
        for (int i = 0; i < loanList.size(); i++) {
            if (loanId == loanList.get(i).id()) {
                loanList.set(i, updatedLoan);
                return Optional.of(updatedLoan);
            }
        }

        return Optional.empty();
    }

}
