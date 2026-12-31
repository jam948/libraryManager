package org.example.libraryManager.dto;

import jakarta.validation.constraints.*;
import org.example.libraryManager.model.Genre;

public record CreateBookRequest(
        @NotBlank(message = "Название книги должно быть непустым!")
        @Size(min = 2, max = 50)
        String title,

        @NotBlank(message = "Имя автора не должно быть пустым!")
        @Size(min = 3, max = 50)
        String author,

        @NotNull(message = "Жанр должен существовать!")
        Genre genre,

        @Min(1700)
        int publicationYear
) {}
