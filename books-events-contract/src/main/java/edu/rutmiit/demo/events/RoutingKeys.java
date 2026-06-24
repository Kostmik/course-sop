package edu.rutmiit.demo.events;

/**
 * Константы для маршрутизации событий в RabbitMQ.
 *
 * Routing key в topic exchange работает как почтовый индекс:
 * - "book.created" — конкретное событие
 * - "book.*"       — все события книг
 * - "#"            — все события вообще
 *
 * Вынесены в контракт, чтобы publisher и consumer использовали одни и те же строки.
 * Рассогласование routing key — частая ошибка, которую трудно отследить.
 */
public final class RoutingKeys {

    private RoutingKeys() {
        // утилитарный класс — экземпляры не создаём
    }

    // Имя общего topic exchange для доменных событий
    public static final String EXCHANGE = "exchanges.events";

    // Routing keys для событий книг
    public static final String EXCHANGE_CREATED = "exchange.created";
    public static final String EXCHANGE_UPDATED = "exchange.updated";
    public static final String EXCHANGE_DELETED = "exchange.deleted";
    public static final String EXCHANGE_ENRICHED = "exchange.enriched";

    // Routing keys для событий авторов
    public static final String CLIENT_CREATED = "client.created";
    public static final String CLIENT_DELETED = "client.deleted";

    // Паттерны для подписки (wildcard)
    public static final String ALL_EXCHANGE_EVENTS = "exchange.*";
    public static final String ALL_CLIENT_EVENTS = "client.*";
    public static final String ALL_EVENTS = "#";
}
