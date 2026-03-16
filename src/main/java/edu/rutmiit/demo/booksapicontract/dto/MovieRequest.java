package edu.rutmiit.demo.booksapicontract.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

@Schema(description = "Запрос на создание или полное обновление фильма")
public record MovieRequest(

        @Schema(description = "Название фильма", example = "Inception", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Название фильма не может быть пустым")
        @Size(max = 500, message = "Название не может превышать 500 символов")
        String title,

        @Schema(description = "Краткое описание фильма")
        @Size(max = 5000, message = "Описание не может превышать 5000 символов")
        String description,

        @Schema(description = "Жанр фильма", example = "Drama")
        @Size(max = 100, message = "Жанр не может превышать 100 символов")
        String genre,

        @Schema(description = "Продолжительность фильма в минутах", example = "148")
        @Min(value = 1, message = "Продолжительность должна быть положительной")
        Integer durationMinutes,

        @Schema(description = "Дата выхода фильма", example = "2010-07-16")
        @PastOrPresent(message = "Дата выхода не может быть в будущем")
        LocalDate releaseDate
) {}
