package edu.rutmiit.demo.booksapicontract.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.time.LocalDate;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Relation(collectionRelation = "movies", itemRelation = "movie")
@Schema(description = "Информация о фильме")
public class MovieResponse extends RepresentationModel<MovieResponse> {

    @Schema(description = "Уникальный идентификатор фильма", example = "1")
    private final Long id;

    @Schema(description = "Название фильма", example = "Inception")
    private final String title;

    @Schema(description = "Описание фильма")
    private final String description;

    @Schema(description = "Жанр фильма", example = "Sci-Fi")
    private final String genre;

    @Schema(description = "Продолжительность фильма в минутах", example = "148")
    private final Integer durationMinutes;

    @Schema(description = "Дата выхода фильма", example = "2010-07-16")
    private final LocalDate releaseDate;

    @Schema(description = "Количество голосов за фильм", example = "25")
    private final Integer votesCount;
}
