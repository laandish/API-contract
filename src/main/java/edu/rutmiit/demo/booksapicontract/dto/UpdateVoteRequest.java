package edu.rutmiit.demo.booksapicontract.dto;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

@Schema(description = "Полное обновление голоса (PUT)")
public record UpdateVoteRequest(

        @Schema(description = "Идентификатор зрителя",
                example = "1",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Идентификатор зрителя обязателен")
        Long viewerId,

        @Schema(description = "Идентификатор фильма, за который голосуют",
                example = "2",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Идентификатор фильма обязателен")
        Long movieId,

        @Schema(description = "Идентификатор сессии голосования",
                example = "10",
                requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Идентификатор сессии голосования обязателен")
        Long votingSessionId
) {}
