package edu.rutmiit.demo.booksapicontract.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
//import edu.rutmiit.demo.booksapicontract.enums.VotingStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Relation(collectionRelation = "votingSessions", itemRelation = "votingSession")
@Schema(description = "Информация о сессии голосования")
public class VotingSessionResponse extends RepresentationModel<VotingSessionResponse> {

    @Schema(description = "Уникальный идентификатор сессии голосования", example = "1")
    private final Long id;

    @Schema(description = "Название сессии голосования",
            example = "Голосование за фильм пятничного показа")
    private final String title;

    @Schema(description = "Описание сессии голосования")
    private final String description;

    @Schema(description = "Дата и время начала голосования", example = "2026-03-20T10:00:00")
    private final LocalDateTime startTime;

    @Schema(description = "Дата и время окончания голосования", example = "2026-03-20T20:00:00")
    private final LocalDateTime endTime;

  //  @Schema(description = "Статус голосования", example = "OPEN")
 //   private final VotingStatus status;

    @Schema(description = "Список идентификаторов фильмов-кандидатов", example = "[1, 2, 3]")
    private final List<Long> candidateMovieIds;

    @Schema(description = "Идентификатор фильма-победителя", example = "2")
    private final Long winnerMovieId;

    @Schema(description = "Общее количество голосов в сессии", example = "57")
    private final Integer totalVotes;
}
