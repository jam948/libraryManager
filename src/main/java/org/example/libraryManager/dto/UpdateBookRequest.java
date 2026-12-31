package org.example.libraryManager.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import org.example.libraryManager.model.Genre;

public record UpdateBookRequest(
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
) {
}
