package edu.rutmiit.demo.booksapicontract.endpoints;


import edu.rutmiit.demo.booksapicontract.config.CinemaApiContractConfig;
import edu.rutmiit.demo.booksapicontract.dto.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Votes", description = "Управление голосами зрителей")
@RequestMapping(
        value = "/api/votes",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public interface VoteApi {

    @Operation(
            summary = "Список голосов",
            description = "Возвращает постраничный список голосов. Можно фильтровать по зрителю, фильму и сессии голосования.",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Список голосов")
    @GetMapping
    PagedModel<EntityModel<VoteResponse>> getAllVotes(
            @Parameter(description = "Фильтр по ID зрителя", example = "1")
            @RequestParam(required = false) Long viewerId,

            @Parameter(description = "Фильтр по ID фильма", example = "2")
            @RequestParam(required = false) Long movieId,

            @Parameter(description = "Фильтр по ID сессии голосования", example = "3")
            @RequestParam(required = false) Long votingSessionId,

            @Parameter(description = "Номер страницы (0..N)", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Размер страницы", example = "20")
            @RequestParam(defaultValue = "20") int size
    );

    @Operation(
            summary = "Получить голос по ID",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Голос найден")
    @ApiResponse(responseCode = "404", description = "Голос не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    EntityModel<VoteResponse> getVoteById(
            @Parameter(description = "ID голоса", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(
            summary = "Создать голос",
            description = "Зритель голосует за фильм в рамках сессии голосования.",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "201", description = "Голос создан")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Фильм, зритель или сессия голосования не найдены",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "409", description = "Зритель уже голосовал в этой сессии",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<EntityModel<VoteResponse>> createVote(
            @Valid @RequestBody VoteRequest request
    );

    @Operation(
            summary = "Удалить голос",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "204", description = "Голос удалён")
    @ApiResponse(responseCode = "404", description = "Голос не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteVote(
            @Parameter(description = "ID голоса", required = true, example = "1")
            @PathVariable Long id
    );
}
