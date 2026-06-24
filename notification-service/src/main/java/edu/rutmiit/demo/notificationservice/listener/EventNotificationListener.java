package edu.rutmiit.demo.notificationservice.listener;

import edu.rutmiit.demo.events.ClientEvent;
import edu.rutmiit.demo.events.EventMetadata;
import edu.rutmiit.demo.events.ExchangeEvent;
import edu.rutmiit.demo.notificationservice.websocket.NotificationWebSocketHandler;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.json.JsonMapper;

import java.time.Instant;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class EventNotificationListener {

    private static final Logger log =
            LoggerFactory.getLogger(EventNotificationListener.class);

    private final NotificationWebSocketHandler webSocketHandler;
    private final JsonMapper jsonMapper;

    private final Set<String> processedEventIds =
            ConcurrentHashMap.newKeySet();

    public EventNotificationListener(
            NotificationWebSocketHandler webSocketHandler,
            JsonMapper jsonMapper
    ) {
        this.webSocketHandler = webSocketHandler;
        this.jsonMapper = jsonMapper;
    }

    @RabbitListener(
            queues = "q.notifications.all",
            messageConverter = ""
    )
    public void handleEvent(Message message) {

        try {

            byte[] body = message.getBody();
            JsonNode root = jsonMapper.readTree(body);

            JsonNode metaNode = root.get("metadata");
            EventMetadata metadata =
                    jsonMapper.treeToValue(metaNode, EventMetadata.class);

            if (!processedEventIds.add(metadata.eventId())) {
                log.warn(
                        "Дубликат уведомления пропущен: eventId={}",
                        metadata.eventId()
                );
                return;
            }

            JsonNode payloadNode = root.get("payload");

            String title =
                    buildTitle(metadata.eventType());

            String description =
                    buildDescription(
                            metadata.eventType(),
                            payloadNode
                    );

            String icon =
                    resolveIcon(metadata.eventType());

            String level =
                    resolveLevel(metadata.eventType());

            String notificationJson =
                    jsonMapper.writeValueAsString(
                            new NotificationPayload(
                                    "NOTIFICATION",
                                    metadata.eventId(),
                                    metadata.eventType(),
                                    title,
                                    description,
                                    icon,
                                    level,
                                    metadata.source(),
                                    metadata.timestamp().toString(),
                                    Instant.now().toString()
                            )
                    );

            webSocketHandler.broadcast(notificationJson);

            log.info(
                    "[NOTIFY] {} | {} (клиентов: {})",
                    metadata.eventType(),
                    description,
                    webSocketHandler.getActiveConnectionCount()
            );

        } catch (Exception e) {

            log.error(
                    "Ошибка обработки события для уведомлений: {}",
                    e.getMessage(),
                    e
            );

            throw new RuntimeException(
                    "Не удалось обработать событие",
                    e
            );
        }
    }

    private String buildTitle(String eventType) {

        return switch (eventType) {

            case "exchange.created" ->
                    "Операция обмена создана";

            case "exchange.updated" ->
                    "Операция обмена обновлена";

            case "exchange.deleted" ->
                    "Операция обмена удалена";

            case "exchange.enriched" ->
                    "Получена аналитика операции";

            case "client.created" ->
                    "Новый клиент";

            case "client.deleted" ->
                    "Клиент удалён";

            default ->
                    "Событие: " + eventType;
        };
    }

    private String buildDescription(
            String eventType,
            JsonNode payload
    ) {

        try {

            return switch (eventType) {

                case "exchange.created" -> {

                    ExchangeEvent.Created e =
                            jsonMapper.treeToValue(
                                    payload,
                                    ExchangeEvent.Created.class
                            );

                    yield String.format(
                            "Создана операция №%d: %s %s на сумму %s",
                            e.exchangeId(),
                            e.operationType(),
                            e.currencyCode(),
                            e.amount()
                    );
                }

                case "exchange.updated" -> {

                    ExchangeEvent.Updated e =
                            jsonMapper.treeToValue(
                                    payload,
                                    ExchangeEvent.Updated.class
                            );

                    yield String.format(
                            "Обновлена операция №%d (%s %s)",
                            e.exchangeId(),
                            e.operationType(),
                            e.currencyCode()
                    );
                }

                case "exchange.deleted" -> {

                    ExchangeEvent.Deleted e =
                            jsonMapper.treeToValue(
                                    payload,
                                    ExchangeEvent.Deleted.class
                            );

                    yield String.format(
                            "Удалена операция №%d",
                            e.exchangeId()
                    );
                }

                case "exchange.enriched" -> {

                    ExchangeEvent.Enriched e =
                            jsonMapper.treeToValue(
                                    payload,
                                    ExchangeEvent.Enriched.class
                            );

                    yield String.format(
                            "Аналитика операции №%d: прибыль %s, отклонение %s%%, тренд %s",
                            e.exchangeId(),
                            e.profit(),
                            e.deviationPercent(),
                            e.marketTrend()
                    );
                }

                case "client.created" -> {

                    ClientEvent.Created e =
                            jsonMapper.treeToValue(
                                    payload,
                                    ClientEvent.Created.class
                            );

                    yield String.format(
                            "Зарегистрирован клиент %s",
                            e.fullName()
                    );
                }

                case "client.deleted" -> {

                    ClientEvent.Deleted e =
                            jsonMapper.treeToValue(
                                    payload,
                                    ClientEvent.Deleted.class
                            );

                    yield String.format(
                            "Удалён клиент %s (операций удалено: %d)",
                            e.fullName(),
                            e.deletedExchangesCount()
                    );
                }

                default ->
                        "Неизвестное событие: " + eventType;
            };

        } catch (Exception e) {

            return "Событие "
                    + eventType
                    + " (ошибка обработки)";
        }
    }

    private String resolveIcon(String eventType) {

        return switch (eventType) {

            case "exchange.created" ->
                    "exchange-plus";

            case "exchange.updated" ->
                    "exchange-edit";

            case "exchange.deleted" ->
                    "exchange-remove";

            case "exchange.enriched" ->
                    "analytics";

            case "client.created" ->
                    "user-plus";

            case "client.deleted" ->
                    "user-remove";

            default ->
                    "bell";
        };
    }

    private String resolveLevel(String eventType) {

        return switch (eventType) {

            case "exchange.deleted",
                 "client.deleted" ->
                    "warning";

            case "exchange.enriched" ->
                    "info";

            default ->
                    "success";
        };
    }

    record NotificationPayload(
            String type,
            String eventId,
            String eventType,
            String title,
            String description,
            String icon,
            String level,
            String source,
            String eventTimestamp,
            String receivedAt
    ) {
    }
}
