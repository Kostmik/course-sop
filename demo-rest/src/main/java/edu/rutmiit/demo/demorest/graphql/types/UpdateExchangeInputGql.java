package edu.rutmiit.demo.demorest.graphql.types;

/**
 * Входной тип для обновления операции обмена.
 * Соответствует input UpdateExchangeInput в GraphQL-схеме.
 */
public record UpdateExchangeInputGql(

        Long clientId,
        String currencyCode,
        java.math.BigDecimal amount,
        String operationType

) {}