package edu.rutmiit.demo.booksapicontract.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;

@Schema(description = "Частичное обновление операции обмена (PATCH). Передайте только те поля, которые нужно изменить. "
        + "Непереданные поля остаются без изменений.")
public record PatchExchangeRequest(

        @Schema(description = "Новый ID клиента", example = "1")
        @Positive(message = "ID клиента должен быть положительным")
        Long clientId,

        @Schema(description = "Новый код валюты", example = "USD")
        @Pattern(regexp = "(?i)^[A-Z]{3}$", message = "Код валюты: ровно три латинские буквы (например USD, EUR)")
        String currencyCode,

        @Schema(description = "Новая сумма операции", example = "10000.00")
        @DecimalMin(value = "0.01", message = "Сумма должна быть больше 0")
        BigDecimal amount,

        @Schema(description = "Новый тип операции: BUY (рубли -> валюта), SELL (валюта -> рубли)", example = "BUY")
        @Pattern(regexp = "(?i)^(BUY|SELL)$", message = "Тип операции: BUY или SELL")
        String operationType
) {}
