package edu.rutmiit.demo.booksapicontract.endpoints;

import edu.rutmiit.demo.booksapicontract.config.ExchangeApiContractConfig;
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

import java.util.List;

@Tag(name = "Exchanges", description = "Операции обмена валют")
@RequestMapping(
        value = "/api/exchanges",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public interface ExchangeApi {

    @Operation(
            summary = "Краткий список операций",
            description = "Возвращает все операции в сокращённом виде (без вложенного клиента).",
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Список операций (краткий)")
    @GetMapping("/summary")
    List<EntityModel<ExchangeSummaryResponse>> getAllExchangesSummary();

    @Operation(
            summary = "Получить операцию по ID",
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Операция найдена")
    @ApiResponse(responseCode = "404", description = "Операция не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    EntityModel<ExchangeResponse> getExchangeById(
            @Parameter(description = "ID операции", required = true, example = "1") @PathVariable Long id
    );

    @Operation(
            summary = "Список операций",
            description = """
                    Постраничный список операций с HATEOAS-ссылками.
                    Фильтры clientId, currencyCode и operationType можно комбинировать.
                    """,
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Постраничный список операций")
    @GetMapping
    PagedModel<EntityModel<ExchangeResponse>> getExchanges(
            @Parameter(description = "Фильтр по ID клиента") @RequestParam(required = false) Long clientId,
            @Parameter(description = "Фильтр по коду валюты", example = "USD") @RequestParam(required = false) String currencyCode,
            @Parameter(description = "Фильтр по типу операции (BUY, SELL)", example = "BUY") @RequestParam(required = false) String operationType,
            @Parameter(description = "Номер страницы (0..N)", example = "0") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы", example = "20") @RequestParam(defaultValue = "20") int size
    );

    @Operation(
            summary = "Создать операцию обмена",
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "201", description = "Операция создана. Location header содержит URI нового ресурса.")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Клиент с указанным clientId не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<EntityModel<ExchangeResponse>> createExchange(@Valid @RequestBody ExchangeRequest request);

    @Operation(
            summary = "Полное обновление операции (PUT)",
            description = "Заменяет все поля операции. Для частичного обновления используйте PATCH.",
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Операция обновлена")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Операция не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    EntityModel<ExchangeResponse> updateExchange(
            @Parameter(description = "ID операции", required = true, example = "1") @PathVariable Long id,
            @Valid @RequestBody UpdateExchangeRequest request
    );

    @Operation(
            summary = "Частичное обновление операции (PATCH)",
            description = """
                    Обновляет только переданные поля (семантика JSON Merge Patch, RFC 7396).
                    Непереданные поля остаются без изменений.
                    """,
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Операция обновлена")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Операция не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    EntityModel<ExchangeResponse> patchExchange(
            @Parameter(description = "ID операции", required = true, example = "1") @PathVariable Long id,
            @Valid @RequestBody PatchExchangeRequest request
    );

    @Operation(
            summary = "Удалить операцию",
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "204", description = "Операция удалена")
    @ApiResponse(responseCode = "404", description = "Операция не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteExchange(
            @Parameter(description = "ID операции", required = true, example = "1") @PathVariable Long id
    );
}
