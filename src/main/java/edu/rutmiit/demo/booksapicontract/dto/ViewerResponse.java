package edu.rutmiit.demo.booksapicontract.dto;


import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Relation(collectionRelation = "viewers", itemRelation = "viewer")
@Schema(description = "Информация о зрителе")
public class ViewerResponse extends RepresentationModel<ViewerResponse> {

    @Schema(description = "Уникальный идентификатор зрителя", example = "1")
    private final Long id;

    @Schema(description = "Имя зрителя", example = "Иван")
    private final String firstName;

    @Schema(description = "Фамилия зрителя", example = "Иванов")
    private final String lastName;

    @Schema(description = "Полное имя зрителя", example = "Иван Иванов")
    private final String fullName;

    @Schema(description = "Email зрителя", example = "ivan@example.com")
    private final String email;

    @Schema(description = "Количество голосов, оставленных зрителем", example = "3")
    private final Integer votesCount;
}
