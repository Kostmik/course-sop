package edu.rutmiit.demo.booksapicontract.endpoints;

import edu.rutmiit.demo.booksapicontract.config.ExchangeApiContractConfig;
import edu.rutmiit.demo.booksapicontract.dto.CurrencyResponse;
import edu.rutmiit.demo.booksapicontract.dto.ErrorResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Tag(name = "Currencies", description = "Справочник валют и курсы")
@RequestMapping(
        value = "/api/currencies",
        produces = MediaType.APPLICATION_JSON_VALUE
)
public interface CurrencyApi {

    @Operation(
            summary = "Список валют",
            description = "Все валюты, доступные в системе (справочник для выбора при обмене и отображения).",
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Список валют")
    @GetMapping
    List<EntityModel<CurrencyResponse>> getCurrencies();

    @Operation(
            summary = "Валюта по коду",
            security = @SecurityRequirement(name = ExchangeApiContractConfig.SECURITY_SCHEME_BEARER)
    )
    @ApiResponse(responseCode = "200", description = "Валюта найдена")
    @ApiResponse(responseCode = "404", description = "Валюта не найдена",
            content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    @GetMapping("/{code}")
    EntityModel<CurrencyResponse> getCurrencyByCode(
            @Parameter(description = "Код валюты", required = true, example = "USD")
            @PathVariable String code
    );
}
