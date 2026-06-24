package edu.rutmiit.demo.demorest.service;

import edu.rutmiit.demo.booksapicontract.dto.*;
import edu.rutmiit.demo.booksapicontract.exception.ResourceNotFoundException;
import edu.rutmiit.demo.demorest.storage.InMemoryStorage;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class ExchangeService {

    private final InMemoryStorage storage;
    private final ClientService clientService;

    public ExchangeService(
            InMemoryStorage storage,
            @Lazy ClientService clientService
    ) {
        this.storage = storage;
        this.clientService = clientService;
    }

    public ExchangeResponse findExchangeById(Long id) {
        return Optional.ofNullable(storage.exchanges.get(id))
                .orElseThrow(() -> new ResourceNotFoundException("Exchange", id));
    }

    public PagedResponse<ExchangeResponse> findAllExchanges(
            Long clientId,
            String currencyCode,
            String operationType,
            int page,
            int size
    ) {

        List<ExchangeResponse> filtered = storage.exchanges.values().stream()
                .filter(e ->
                        clientId == null ||
                                (e.getClient() != null &&
                                        e.getClient().getId().equals(clientId)))
                .filter(e ->
                        currencyCode == null ||
                                currencyCode.equalsIgnoreCase(e.getCurrencyCode()))
                .filter(e ->
                        operationType == null ||
                                operationType.equalsIgnoreCase(e.getOperationType()))
                .sorted(Comparator.comparingLong(ExchangeResponse::getId))
                .toList();

        int totalElements = filtered.size();

        int totalPages = size > 0
                ? (int) Math.ceil((double) totalElements / size)
                : 1;

        int from = page * size;
        int to = Math.min(from + size, totalElements);

        List<ExchangeResponse> content =
                from >= totalElements
                        ? List.of()
                        : filtered.subList(from, to);

        return new PagedResponse<>(
                content,
                page,
                size,
                totalElements,
                totalPages,
                page >= totalPages - 1
        );
    }

    public ExchangeResponse createExchange(ExchangeRequest request) {

        ClientResponse client =
                clientService.findById(request.clientId());

        long id = storage.exchangeSequence.incrementAndGet();

        ExchangeResponse exchange = ExchangeResponse.builder()
                .id(id)
                .client(client)
                .currencyCode(request.currencyCode().toUpperCase())
                .amount(request.amount())
                .rate(generateRate(request.currencyCode()))
                .operationType(request.operationType().toUpperCase())
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();

        storage.exchanges.put(id, exchange);

        return exchange;
    }

    public ExchangeResponse updateExchange(Long id, UpdateExchangeRequest request) {

        ExchangeResponse existing = findExchangeById(id);

        ClientResponse client =
                clientService.findById(request.clientId());

        ExchangeResponse updated = ExchangeResponse.builder()
                .id(existing.getId())
                .client(client)
                .currencyCode(request.currencyCode().toUpperCase())
                .amount(request.amount())
                .rate(existing.getRate())
                .operationType(request.operationType().toUpperCase())
                .createdAt(existing.getCreatedAt())
                .updatedAt(LocalDateTime.now())
                .build();

        storage.exchanges.put(id, updated);

        return updated;
    }

    public ExchangeResponse patch(Long id, PatchExchangeRequest request) {

        ExchangeResponse existing = findExchangeById(id);

        ClientResponse client = existing.getClient();

        if (request.clientId() != null) {
            client = clientService.findById(request.clientId());
        }

        ExchangeResponse updated = ExchangeResponse.builder()
                .id(existing.getId())
                .client(client)
                .currencyCode(
                        request.currencyCode() != null
                                ? request.currencyCode().toUpperCase()
                                : existing.getCurrencyCode()
                )
                .amount(
                        request.amount() != null
                                ? request.amount()
                                : existing.getAmount()
                )
                .rate(existing.getRate())
                .operationType(
                        request.operationType() != null
                                ? request.operationType().toUpperCase()
                                : existing.getOperationType()
                )
                .createdAt(existing.getCreatedAt())
                .updatedAt(LocalDateTime.now())
                .build();

        storage.exchanges.put(id, updated);

        return updated;
    }

    public void deleteExchange(Long id) {
        findExchangeById(id);
        storage.exchanges.remove(id);
    }

    public void deleteExchangesByClientId(Long clientId) {

        List<Long> ids = storage.exchanges.values().stream()
                .filter(e ->
                        e.getClient() != null &&
                                e.getClient().getId().equals(clientId))
                .map(ExchangeResponse::getId)
                .toList();

        ids.forEach(storage.exchanges::remove);
    }

    public List<ExchangeSummaryResponse> findAllSummary() {

        return storage.exchanges.values().stream()
                .sorted(Comparator.comparingLong(ExchangeResponse::getId))
                .map(exchange -> ExchangeSummaryResponse.builder()
                        .id(exchange.getId())
                        .clientName(exchange.getClient().getFullName())
                        .currencyCode(exchange.getCurrencyCode())
                        .amount(exchange.getAmount())
                        .rate(exchange.getRate())
                        .operationType(exchange.getOperationType())
                        .build())
                .toList();
    }

    private BigDecimal generateRate(String currencyCode) {

        return switch (currencyCode.toUpperCase()) {
            case "USD" -> BigDecimal.valueOf(90.50);
            case "EUR" -> BigDecimal.valueOf(98.20);
            case "GBP" -> BigDecimal.valueOf(110.00);
            default -> BigDecimal.valueOf(75.00);
        };
    }
}