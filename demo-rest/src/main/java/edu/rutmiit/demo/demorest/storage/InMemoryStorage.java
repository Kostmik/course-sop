package edu.rutmiit.demo.demorest.storage;

import edu.rutmiit.demo.booksapicontract.dto.ClientRequest;
import edu.rutmiit.demo.booksapicontract.dto.ClientResponse;
import edu.rutmiit.demo.booksapicontract.dto.ExchangeResponse;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Component
public class InMemoryStorage {

    public final Map<Long, ClientResponse> clients = new ConcurrentHashMap<>();
    public final Map<Long, ExchangeResponse> exchanges = new ConcurrentHashMap<>();

    public final AtomicLong clientSequence = new AtomicLong(0);
    public final AtomicLong exchangeSequence = new AtomicLong(0);

    @PostConstruct
    public void init() {

        long client1Id = clientSequence.incrementAndGet();
        clients.put(client1Id, ClientResponse.builder()
                .id(client1Id)
                .firstName("Иван")
                .lastName("Иванов")
                .fullName("Иван Иванов")
                .email("ivan@example.com")
                .phone("+79000000001")
                .birthDate(LocalDate.of(1828, 9, 9))
                .bankAccount("ACC-001")
                .build());

        long client2Id = clientSequence.incrementAndGet();
        clients.put(client2Id, ClientResponse.builder()
                .id(client2Id)
                .firstName("Пётр")
                .lastName("Петров")
                .fullName("Пётр Петров")
                .email("pyotr@example.com")
                .phone("+79000000002")
                .birthDate(LocalDate.of(1821, 11, 11))
                .bankAccount("ACC-002")
                .build());

        long ex1 = exchangeSequence.incrementAndGet();
        exchanges.put(ex1, ExchangeResponse.builder()
                .id(ex1)
                .client(clients.get(client1Id))
                .currencyCode("USD")
                .amount(BigDecimal.valueOf(1000))
                .rate(BigDecimal.valueOf(90.5))
                .operationType("BUY")
                .createdAt(java.time.LocalDateTime.now())
                .updatedAt(java.time.LocalDateTime.now())
                .build());

        long ex2 = exchangeSequence.incrementAndGet();
        exchanges.put(ex2, ExchangeResponse.builder()
                .id(ex2)
                .client(clients.get(client2Id))
                .currencyCode("EUR")
                .amount(BigDecimal.valueOf(500))
                .rate(BigDecimal.valueOf(98.2))
                .operationType("SELL")
                .createdAt(java.time.LocalDateTime.now())
                .updatedAt(java.time.LocalDateTime.now())
                .build());

        long ex3 = exchangeSequence.incrementAndGet();
        exchanges.put(ex3, ExchangeResponse.builder()
                .id(ex3)
                .client(clients.get(client1Id))
                .currencyCode("GBP")
                .amount(BigDecimal.valueOf(750))
                .rate(BigDecimal.valueOf(110.0))
                .operationType("BUY")
                .createdAt(java.time.LocalDateTime.now())
                .updatedAt(java.time.LocalDateTime.now())
                .build());
    }
}