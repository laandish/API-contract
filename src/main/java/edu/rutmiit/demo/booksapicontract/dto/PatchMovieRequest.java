package edu.rutmiit.demo.booksapicontract.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Schema(description = "Частичное обновление фильма (PATCH)")
public record PatchMovieRequest(

        @Schema(description = "Новое название фильма", example = "Inception")
        @Size(max = 500, message = "Название не может превышать 500 символов")
        String title,

        @Schema(description = "Новое описание фильма")
        @Size(max = 5000, message = "Описание не может превышать 5000 символов")
        String description,

        @Schema(description = "Новый жанр фильма", example = "Sci-Fi")
        @Size(max = 100, message = "Жанр не может превышать 100 символов")
        String genre,

        @Schema(description = "Новая продолжительность фильма")
        @Min(value = 1, message = "Продолжительность должна быть положительной")
        Integer durationMinutes,

        @Schema(description = "Новая дата выхода фильма", example = "2010-07-16")
        @PastOrPresent(message = "Дата выхода не может быть в будущем")
        LocalDate releaseDate
) {}
