package org.example.libraryManager.model;

import java.time.LocalDate;

public record Loan(
        long id,
        long bookId,
        String reader,
        LocalDate issuedDate,
        LocalDate returnDate
) {}
