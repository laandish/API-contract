package edu.rutmiit.demo.booksapicontract.dto;


import edu.rutmiit.demo.booksapicontract.validation.ValidVotingSession;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.List;

@ValidVotingSession
@Schema(description = "Запрос на создание или полное обновление сессии голосования")
public record VotingSessionRequest(

        @Schema(description = "Название сессии голосования",
                example = "Голосование за фильм пятничного показа",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Название сессии голосования не может быть пустым")
        @Size(max = 255, message = "Название не может превышать 255 символов")
        String title,

        @Schema(description = "Описание сессии голосования",
                example = "Зрители выбирают фильм, который покажут в пятницу вечером")
        @Size(max = 2000, message = "Описание не может превышать 2000 символов")
        String description,

        @Schema(description = "Дата и время начала голосования",
                example = "2026-03-20T10:00:00",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @FutureOrPresent(message = "Дата начала не может быть в прошлом")
        LocalDateTime startTime,

        @Schema(description = "Дата и время окончания голосования",
                example = "2026-03-20T20:00:00",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @Future(message = "Дата окончания должна быть в будущем")
        LocalDateTime endTime,

        @Schema(description = "Список идентификаторов фильмов-кандидатов",
                example = "[1, 2, 3]",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotEmpty(message = "Список фильмов для голосования не может быть пустым")
        List<Long> candidateMovieIds
) {}
