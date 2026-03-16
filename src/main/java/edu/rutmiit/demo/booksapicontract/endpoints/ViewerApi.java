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

@Tag(name = "Viewers", description = "Управление зрителями")
@RequestMapping(
        value = "/api/viewers",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public interface ViewerApi {

    @Operation(
            summary = "Список зрителей",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Список зрителей")
    @GetMapping
    PagedModel<EntityModel<ViewerResponse>> getAllViewers(
            @Parameter(description = "Номер страницы (0..N)", example = "0")
            @RequestParam(defaultValue = "0") int page,

            @Parameter(description = "Размер страницы", example = "20")
            @RequestParam(defaultValue = "20") int size
    );

    @Operation(
            summary = "Получить зрителя по ID",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Зритель найден")
    @ApiResponse(responseCode = "404", description = "Зритель не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    EntityModel<ViewerResponse> getViewerById(
            @Parameter(description = "ID зрителя", required = true, example = "1")
            @PathVariable Long id
    );

    @Operation(
            summary = "Создать зрителя",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "201", description = "Зритель создан. Location header содержит URI нового ресурса.")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<EntityModel<ViewerResponse>> createViewer(
            @Valid @RequestBody ViewerRequest request
    );

    @Operation(
            summary = "Полное обновление зрителя (PUT)",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Зритель обновлён")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Зритель не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    EntityModel<ViewerResponse> updateViewer(
            @Parameter(description = "ID зрителя", required = true, example = "1")
            @PathVariable Long id,
            @Valid @RequestBody UpdateViewerRequest request
    );

    @Operation(
            summary = "Частичное обновление зрителя (PATCH)",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Зритель обновлён")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Зритель не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    EntityModel<ViewerResponse> patchViewer(
            @Parameter(description = "ID зрителя", required = true, example = "1")
            @PathVariable Long id,
            @Valid @RequestBody PatchViewerRequest request
    );

    @Operation(
            summary = "Удалить зрителя",
            security = @SecurityRequirement(name = CinemaApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "204", description = "Зритель удалён")
    @ApiResponse(responseCode = "404", description = "Зритель не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteViewer(
            @Parameter(description = "ID зрителя", required = true, example = "1")
            @PathVariable Long id
    );
}
