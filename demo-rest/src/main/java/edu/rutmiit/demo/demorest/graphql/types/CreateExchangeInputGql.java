package edu.rutmiit.demo.demorest.graphql.types;

/**
 * Входной тип для создания операции обмена.
 * Соответствует input CreateExchangeInput в GraphQL-схеме.
 */
public record CreateExchangeInputGql(

        Long clientId,
        String currencyCode,
        java.math.BigDecimal amount,
        String operationType

) {}