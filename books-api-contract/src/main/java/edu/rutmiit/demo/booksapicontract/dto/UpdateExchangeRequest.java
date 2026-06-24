package edu.rutmiit.demo.booksapicontract.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Schema(description = "Полное обновление операции обмена (PUT). Все поля обязательны.")
public record UpdateExchangeRequest(

        @Schema(description = "ID клиента", example = "1", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "ID клиента обязателен")
        @Positive(message = "ID клиента должен быть положительным")
        Long clientId,

        @Schema(description = "Код валюты", example = "USD", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Код валюты обязателен")
        @Pattern(regexp = "(?i)^[A-Z]{3}$", message = "Код валюты: ровно три латинские буквы (например USD, EUR)")
        String currencyCode,

        @Schema(description = "Сумма операции", example = "10000.00", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Сумма обязательна")
        @DecimalMin(value = "0.01", message = "Сумма должна быть больше 0")
        BigDecimal amount,

        @Schema(description = "Тип операции: BUY (рубли -> валюта), SELL (валюта -> рубли)", example = "BUY", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "Тип операции обязателен")
        @Pattern(regexp = "(?i)^(BUY|SELL)$", message = "Тип операции: BUY или SELL")
        String operationType

) {}
