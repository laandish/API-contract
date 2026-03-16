package edu.rutmiit.demo.booksapicontract.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

@Schema(description = "Частичное обновление сессии голосования (PATCH)")
public record PatchVotingSessionRequest(

        @Schema(description = "Новое название сессии голосования",
                example = "Голосование за фильм субботнего показа")
        @Size(max = 255, message = "Название не может превышать 255 символов")
        String title,

        @Schema(description = "Новое описание сессии голосования")
        @Size(max = 2000, message = "Описание не может превышать 2000 символов")
        String description,

        @Schema(description = "Новая дата и время начала голосования",
                example = "2026-03-20T10:00:00")
        @FutureOrPresent(message = "Дата начала не может быть в прошлом")
        LocalDateTime startTime,

        @Schema(description = "Новая дата и время окончания голосования",
                example = "2026-03-20T20:00:00")
        @Future(message = "Дата окончания должна быть в будущем")
        LocalDateTime endTime,

        @Schema(description = "Новый список идентификаторов фильмов-кандидатов",
                example = "[1, 2, 3]")
        List<Long> candidateMovieIds
) {}
