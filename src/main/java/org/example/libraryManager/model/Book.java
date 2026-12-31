package org.example.libraryManager.model;

public record Book(
        long id,
        String title,
        String author,
        Genre genre,
        int publicationYear
) {}


