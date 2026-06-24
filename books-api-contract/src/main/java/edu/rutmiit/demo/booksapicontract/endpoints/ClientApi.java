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

@Tag(name = "Clients", description = "Клиенты обменника")
@RequestMapping(
        value = "/api/clients",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public interface ClientApi {

    @Operation(
            summary = "Список клиентов",
            description = "Возвращает постраничный список клиентов с HATEOAS-ссылками.",
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Список клиентов")
    @GetMapping
    PagedModel<EntityModel<ClientResponse>> getAllClients(
            @Parameter(description = "Номер страницы (0..N)", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы", example = "20")
            @RequestParam(defaultValue = "20") int size
    );

    @Operation(
            summary = "Получить клиента по ID",
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Клиент найден")
    @ApiResponse(responseCode = "404", description = "Клиент не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}")
    EntityModel<ClientResponse> getClientById(
            @Parameter(description = "ID клиента", required = true, example = "1") @PathVariable Long id
    );

    @Operation(
            summary = "Поиск клиентов по имени",
            description = "Возвращает список клиентов, имя или фамилия которых содержит указанную строку.",
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Список найденных клиентов")
    @GetMapping("/search")
    PagedModel<EntityModel<ClientResponse>> searchClients(
            @Parameter(description = "Строка для поиска", example = "Иван")
            @RequestParam String query,
            @Parameter(description = "Номер страницы", example = "0")
            @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы", example = "20")
            @RequestParam(defaultValue = "20") int size
    );

    @Operation(
            summary = "Создать клиента",
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "201", description = "Клиент создан. Location header содержит URI нового ресурса.")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    ResponseEntity<EntityModel<ClientResponse>> createClient(@Valid @RequestBody ClientRequest request);

    @Operation(
            summary = "Полное обновление клиента (PUT)",
            description = "Заменяет все поля клиента. Для частичного обновления используйте PATCH.",
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Клиент обновлён")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Клиент не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    EntityModel<ClientResponse> updateClient(
            @Parameter(description = "ID клиента", required = true, example = "1") @PathVariable Long id,
            @Valid @RequestBody ClientRequest request
    );

    @Operation(
            summary = "Частичное обновление клиента (PATCH)",
            description = """
                    Обновляет только переданные поля (семантика JSON Merge Patch, RFC 7396).
                    Непереданные поля остаются без изменений.
                    """,
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Клиент обновлён")
    @ApiResponse(responseCode = "400", description = "Ошибка валидации",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @ApiResponse(responseCode = "404", description = "Клиент не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @PatchMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE)
    EntityModel<ClientResponse> patchClient(
            @Parameter(description = "ID клиента", required = true, example = "1") @PathVariable Long id,
            @Valid @RequestBody PatchClientRequest request
    );

    @Operation(
            summary = "Удалить клиента",
            description = "Удаляет клиента. Операции обмена при необходимости обрабатываются на стороне сервиса (каскад или ограничение).",
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "204", description = "Клиент удалён")
    @ApiResponse(responseCode = "404", description = "Клиент не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    void deleteClient(
            @Parameter(description = "ID клиента", required = true, example = "1") @PathVariable Long id
    );

    @Operation(
            summary = "Операции клиента",
            description = """
                    Постраничный список операций обмена указанного клиента.
                    REST-суб-ресурс: /clients/{id}/exchanges.
                    """,
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Список операций клиента")
    @ApiResponse(responseCode = "404", description = "Клиент не найден",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{id}/exchanges")
    PagedModel<EntityModel<ExchangeResponse>> getExchangesByClient(
            @Parameter(description = "ID клиента", required = true, example = "1") @PathVariable Long id,
            @Parameter(description = "Номер страницы (0..N)", example = "0") @RequestParam(defaultValue = "0") int page,
            @Parameter(description = "Размер страницы", example = "20") @RequestParam(defaultValue = "20") int size
    );
}
