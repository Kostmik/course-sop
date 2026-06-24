package edu.rutmiit.demo.demorest.event;

import edu.rutmiit.demo.booksapicontract.dto.ExchangeResponse;
import edu.rutmiit.demo.events.ExchangeEvent;
import edu.rutmiit.demo.events.EventEnvelope;
import edu.rutmiit.demo.events.RoutingKeys;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

/**
 * Публикация доменных событий книг в RabbitMQ.
 *
 * Паттерн: BookService вызывает publish-метод ПОСЛЕ успешного завершения
 * бизнес-операции. Если RabbitMQ недоступен — событие логируется как ошибка,
 * но основная операция (создание/удаление книги) НЕ откатывается.
 *
 * Это паттерн «fire-and-forget» — допустимая потеря события лучше,
 * чем отказ бизнес-операции из-за недоступности брокера.
 *
 * В промышленных системах для гарантированной доставки используют:
 * - Transactional Outbox (запись события в БД в одной транзакции с данными),
 * - Change Data Capture (Debezium/Kafka Connect).
 */
@Component
public class ExchangeEventPublisher {

    private static final Logger log = LoggerFactory.getLogger(ExchangeEventPublisher.class);
    private static final String SOURCE = "demo-rest";

    private final RabbitTemplate rabbitTemplate;

    public ExchangeEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    /**
     * Публикует событие «книга создана».
     */
    public void publishCreated(ExchangeResponse exchange) {
        var event = new ExchangeEvent.Created(
                exchange.getId(),
                exchange.getClient().getId(),
                exchange.getCurrencyCode(),
                exchange.getAmount(),
                exchange.getRate(),
                exchange.getOperationType(),
                exchange.getCreatedAt().toLocalDate(),
                exchange.getUpdatedAt().toLocalDate()
        );
        send(RoutingKeys.EXCHANGE_CREATED, event);
    }

    /**
     * Публикует событие «книга обновлена».
     */
    public void publishUpdated(ExchangeResponse exchange) {
        var event = new ExchangeEvent.Updated(
                exchange.getId(),
                exchange.getClient().getId(),
                exchange.getCurrencyCode(),
                exchange.getAmount(),
                exchange.getRate(),
                exchange.getOperationType(),
                exchange.getCreatedAt().toLocalDate(),
                exchange.getUpdatedAt().toLocalDate()
        );
        send(RoutingKeys.EXCHANGE_UPDATED, event);
    }

    /**
     * Публикует событие «книга удалена».
     */
    public void publishDeleted(Long exchangeId) {
        var event = new ExchangeEvent.Deleted(exchangeId);
        send(RoutingKeys.EXCHANGE_DELETED, event);
    }

    /**
     * Отправляет событие в RabbitMQ, обёрнутое в EventEnvelope.
     *
     * convertAndSend:
     * - 1й аргумент: имя exchange
     * - 2й аргумент: routing key (определяет, в какие очереди попадёт сообщение)
     * - 3й аргумент: объект, который Jackson сериализует в JSON
     *
     * try-catch гарантирует, что ошибка публикации не сломает основной бизнес-поток.
     */
    private void send(String routingKey, ExchangeEvent event) {
        try {
            EventEnvelope<ExchangeEvent> envelope = EventEnvelope.wrap(event, SOURCE, routingKey);
            rabbitTemplate.convertAndSend(RoutingKeys.EXCHANGE, routingKey, envelope);
            log.info("Событие отправлено: {} [eventId={}]", routingKey, envelope.metadata().eventId());
        } catch (Exception e) {
            log.error("Не удалось отправить событие {}: {}", routingKey, e.getMessage());
        }
    }
}
