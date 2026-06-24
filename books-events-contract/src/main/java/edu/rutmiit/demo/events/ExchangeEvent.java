package edu.rutmiit.demo.events;

import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * Семейство событий, связанных с книгами.
 *
 * Sealed interface (Java 17+) ограничивает набор наследников — компилятор гарантирует,
 * что BookEvent может быть ТОЛЬКО Created, Updated или Deleted.
 * Это делает switch/pattern matching исчерпывающим (exhaustive):
 *
 *   switch (event) {
 *       case BookEvent.Created c -> ...
 *       case BookEvent.Updated u -> ...
 *       case BookEvent.Deleted d -> ...
 *       // компилятор знает, что других вариантов нет
 *   }
 *
 * Полиморфная десериализация выполняется не через Jackson-аннотации,
 * а через поле eventType в EventMetadata — consumer определяет конкретный тип
 * по routing key и десериализует payload в нужный record напрямую.
 */
public sealed interface ExchangeEvent {

    /**
     * Книга создана. Содержит все ключевые атрибуты новой книги.
     */
    record Created(
            Long exchangeId,
            Long clientId,
            String currencyCode,
            BigDecimal amount,
            BigDecimal rate,
            String operationType,
            LocalDate createdAt,
            LocalDate updatedAt
    ) implements ExchangeEvent {}

    /**
     * Книга обновлена. Содержит актуальное состояние после обновления.
     * В промышленных системах здесь могут быть и старые значения (before/after),
     * но для демонстрации достаточно нового состояния.
     */
    record Updated(
            Long exchangeId,
            Long clientId,
            String currencyCode,
            BigDecimal amount,
            BigDecimal rate,
            String operationType,
            LocalDate createdAt,
            LocalDate updatedAt
    ) implements ExchangeEvent {}

    /**
     * Книга удалена. Достаточно идентификатора — после удаления данных нет.
     */
    record Deleted(
            Long exchangeId
    ) implements ExchangeEvent {}

    /**
     * Книга обогащена аналитикой — результат gRPC-вызова к analytics-серверу.
     *
     * Событие публикуется grpc-enrichment-client после получения ответа
     * от grpc-analytics-server. Содержит вычисленные метрики книги.
     */
    record Enriched(
            Long exchangeId,
            BigDecimal marketRate,
            BigDecimal clientRate,
            BigDecimal spread,
            BigDecimal deviationPercent,
            BigDecimal profit,
            String marketTrend
    ) implements ExchangeEvent {}
}
