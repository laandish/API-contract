package edu.rutmiit.demo.booksapicontract.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.time.LocalDateTime;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Relation(collectionRelation = "votes", itemRelation = "vote")
@Schema(description = "Информация о голосе")
public class VoteResponse extends RepresentationModel<VoteResponse> {

    @Schema(description = "Уникальный идентификатор голоса", example = "100")
    private final Long id;

    @Schema(description = "Идентификатор зрителя", example = "1")
    private final Long viewerId;

    @Schema(description = "Идентификатор фильма, за который отдан голос", example = "2")
    private final Long movieId;

    @Schema(description = "Идентификатор сессии голосования", example = "10")
    private final Long votingSessionId;

    @Schema(description = "Дата и время создания голоса", example = "2026-03-20T15:30:00")
    private final LocalDateTime createdAt;
}
