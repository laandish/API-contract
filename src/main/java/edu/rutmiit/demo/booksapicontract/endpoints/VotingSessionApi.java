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

@Tag(name = "Voting Sessions", description = "Управление сессиями голосования за фильмы")
@RequestMapping(
        value = "/api/voting-sessions",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public interface VotingSessionApi {

    @Operation(
            summary = "Список сессий голосования",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Список сессий голосования")
    @GetMapping
    PagedModel<EntityModel<VotingSessionResponse>> getAllVotingSessions(
            @Parameter(description = "Фильтр по статусу", example = "OPEN")
            @RequestParam(required = false) String status,

            @Parameter(description = "Номер страницы (0..N)", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Размер страницы", example = "20")
            @RequestParam(defaultValue = "20") int size
    );

    @Operation(
            summary = "Получить сессию голосования по ID",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Сессия голосования найдена")
    @ApiResponse(responseCode = "404", description = "Сессия голосования не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    EntityModel<VotingSessionResponse> getVotingSessionById(
            @Parameter(description = "ID сессии голосования", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(
            summary = "Создать сессию голосования",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "201", description = "Сессия голосования создана")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<EntityModel<VotingSessionResponse>> createVotingSession(
            @Valid @RequestBody VotingSessionRequest request
    );

    @Operation(
            summary = "Полное обновление сессии голосования (PUT)",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Сессия голосования обновлена")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Сессия голосования не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    EntityModel<VotingSessionResponse> updateVotingSession(
            @Parameter(description = "ID сессии голосования", required = true, example = "1")
            @PathVariable Long id,
            @Valid @RequestBody UpdateVotingSessionRequest request
    );

    @Operation(
            summary = "Частичное обновление сессии голосования (PATCH)",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Сессия голосования обновлена")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Сессия голосования не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    EntityModel<VotingSessionResponse> patchVotingSession(
            @Parameter(description = "ID сессии голосования", required = true, example = "1")
            @PathVariable Long id,
            @Valid @RequestBody PatchVotingSessionRequest request
    );

    @Operation(
            summary = "Удалить сессию голосования",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "204", description = "Сессия голосования удалена")
    @ApiResponse(responseCode = "404", description = "Сессия голосования не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteVotingSession(
            @Parameter(description = "ID сессии голосования", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(
            summary = "Получить результат голосования",
            description = "Возвращает текущий или финальный результат по сессии голосования.",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Результат голосования")
    @ApiResponse(responseCode = "404", description = "Сессия голосования не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}/result")
    EntityModel<VotingSessionResponse> getVotingSessionResult(
            @Parameter(description = "ID сессии голосования", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(
            summary = "Голоса сессии голосования",
            description = "Возвращает постраничный список голосов в рамках указанной сессии.",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Список голосов")
    @ApiResponse(responseCode = "404", description = "Сессия голосования не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}/votes")
    PagedModel<EntityModel<VoteResponse>> getVotesByVotingSession(
            @Parameter(description = "ID сессии голосования", required = true, example = "1")
            @PathVariable Long id,

            @Parameter(description = "Номер страницы (0..N)", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Размер страницы", example = "20")
            @RequestParam(defaultValue = "20") int size
    );
}
