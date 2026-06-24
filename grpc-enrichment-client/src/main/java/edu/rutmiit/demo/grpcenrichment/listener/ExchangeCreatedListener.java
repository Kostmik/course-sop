package edu.rutmiit.demo.grpcenrichment.listener;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import edu.rutmiit.demo.events.EventMetadata;
import edu.rutmiit.demo.events.ExchangeEvent;
import edu.rutmiit.demo.grpc.AnalyzeExchangeRequest;
import edu.rutmiit.demo.grpc.AnalyzeExchangeResponse;
import edu.rutmiit.demo.grpc.ExchangeAnalyticsGrpc;
import edu.rutmiit.demo.grpcenrichment.publisher.EnrichmentEventPublisher;
import io.grpc.StatusRuntimeException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.core.Message;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class ExchangeCreatedListener {

    private static final Logger log =
            LoggerFactory.getLogger(ExchangeCreatedListener.class);

    private final ExchangeAnalyticsGrpc.ExchangeAnalyticsBlockingStub analyticsStub;
    private final EnrichmentEventPublisher enrichmentPublisher;
    private final ObjectMapper objectMapper;

    public ExchangeCreatedListener(
            ExchangeAnalyticsGrpc.ExchangeAnalyticsBlockingStub analyticsStub,
            EnrichmentEventPublisher enrichmentPublisher,
            ObjectMapper objectMapper
    ) {
        this.analyticsStub = analyticsStub;
        this.enrichmentPublisher = enrichmentPublisher;
        this.objectMapper = objectMapper;
    }

    @RabbitListener(queues = "q.enrichment.exchange-created")
    public void handleExchangeCreated(Message message) {

        try {
            JsonNode root = objectMapper.readTree(message.getBody());

            EventMetadata metadata =
                    objectMapper.treeToValue(root.get("metadata"), EventMetadata.class);

            ExchangeEvent.Created exchangeCreated =
                    objectMapper.treeToValue(root.get("payload"), ExchangeEvent.Created.class);

            log.info("exchange.created received: id={}, eventId={}",
                    exchangeCreated.exchangeId(),
                    metadata.eventId());

            AnalyzeExchangeRequest grpcRequest =
                    AnalyzeExchangeRequest.newBuilder()
                            .setExchangeId(String.valueOf(exchangeCreated.exchangeId()))
                            .setClientId(String.valueOf(exchangeCreated.clientId()))
                            .setCurrencyCode(exchangeCreated.currencyCode())
                            .setAmount(exchangeCreated.amount().doubleValue())
                            .setRate(exchangeCreated.rate().doubleValue())
                            .setOperationType(exchangeCreated.operationType())
                            .build();

            AnalyzeExchangeResponse grpcResponse =
                    analyticsStub.analyzeExchange(grpcRequest);

            ExchangeEvent.Enriched enriched =
                    new ExchangeEvent.Enriched(
                            exchangeCreated.exchangeId(),
                            BigDecimal.valueOf(grpcResponse.getMarketRate()),
                            exchangeCreated.rate(),
                            BigDecimal.valueOf(grpcResponse.getSpread()),
                            BigDecimal.valueOf(grpcResponse.getDeviationPercent()),
                            BigDecimal.valueOf(grpcResponse.getSpread()
                                    * exchangeCreated.amount().doubleValue()),
                            grpcResponse.getMarketTrend()
                    );

            enrichmentPublisher.publishEnriched(enriched);

            log.info("exchange.enriched published: {}", exchangeCreated.exchangeId());

        } catch (StatusRuntimeException e) {
            log.error("gRPC error: {}", e.getStatus());
            throw new RuntimeException(e);

        } catch (Exception e) {
            log.error("listener error: {}", e.getMessage(), e);
            throw new RuntimeException(e);
        }
    }
}