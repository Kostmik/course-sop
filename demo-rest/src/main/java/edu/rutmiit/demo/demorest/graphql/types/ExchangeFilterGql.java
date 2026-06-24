package edu.rutmiit.demo.demorest.graphql.types;

/**
 * Входной тип для фильтрации операций обмена валют.
 * Все поля необязательны — клиент передаёт только нужные фильтры.
 */
public record ExchangeFilterGql(

        Long clientId,
        String currencyCode,
        String operationType

) {}