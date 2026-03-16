package edu.rutmiit.demo.booksapicontract.dto;


import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Частичное обновление голоса (PATCH)")
public record PatchVoteRequest(

        @Schema(description = "Новый идентификатор зрителя", example = "1")
        Long viewerId,

        @Schema(description = "Новый идентификатор фильма", example = "2")
        Long movieId,

        @Schema(description = "Новый идентификатор сессии голосования", example = "10")
        Long votingSessionId
) {}
