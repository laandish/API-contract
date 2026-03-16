package edu.rutmiit.demo.booksapicontract.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

@Schema(description = "Частичное обновление зрителя (PATCH)")
public record PatchViewerRequest(

        @Schema(description = "Новое имя зрителя", example = "Иван")
        @Size(max = 100, message = "Имя не может превышать 100 символов")
        String firstName,

        @Schema(description = "Новая фамилия зрителя", example = "Иванов")
        @Size(max = 100, message = "Фамилия не может превышать 100 символов")
        String lastName,

        @Schema(description = "Новый email зрителя", example = "ivan@example.com")
        @Email(message = "Некорректный формат email")
        @Size(max = 255, message = "Email не может превышать 255 символов")
        String email
) {}
