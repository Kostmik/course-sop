package edu.rutmiit.demo.booksapicontract.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import org.springframework.hateoas.RepresentationModel;
import org.springframework.hateoas.server.core.Relation;

import java.math.BigDecimal;

@Getter
@Builder
@EqualsAndHashCode(callSuper = false)
@JsonInclude(JsonInclude.Include.NON_NULL)
@Relation(collectionRelation = "exchanges", itemRelation = "exchange")
@Schema(description = "Краткая информация об операции обмена валют")
public class ExchangeSummaryResponse extends RepresentationModel<ExchangeSummaryResponse> {

    @Schema(description = "Уникальный идентификатор операции", example = "1")
    private final Long id;

    @Schema(description = "Полное имя клиента", example = "Иван Иванов")
    private final String clientName;

    @Schema(description = "Код валюты", example = "USD")
    private final String currencyCode;

    @Schema(description = "Сумма операции", example = "10000.00")
    private final BigDecimal amount;

    @Schema(description = "Курс валюты", example = "90.50")
    private final BigDecimal rate;

    @Schema(description = "Тип операции: BUY или SELL", example = "BUY")
    private final String operationType;
}