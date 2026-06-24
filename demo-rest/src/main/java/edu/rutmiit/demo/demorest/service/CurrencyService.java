package edu.rutmiit.demo.demorest.service;

import edu.rutmiit.demo.booksapicontract.dto.CurrencyResponse;
import edu.rutmiit.demo.booksapicontract.exception.ResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CurrencyService {

    private final List<CurrencyResponse> currencies = List.of(

            CurrencyResponse.builder()
                    .code("USD")
                    .name("Доллар США")
                    .minorUnit(2)
                    .exchangeAllowed(true)
                    .build(),

            CurrencyResponse.builder()
                    .code("EUR")
                    .name("Евро")
                    .minorUnit(2)
                    .exchangeAllowed(true)
                    .build(),

            CurrencyResponse.builder()
                    .code("GBP")
                    .name("Фунт стерлингов")
                    .minorUnit(2)
                    .exchangeAllowed(true)
                    .build(),

            CurrencyResponse.builder()
                    .code("JPY")
                    .name("Японская иена")
                    .minorUnit(0)
                    .exchangeAllowed(true)
                    .build(),

            CurrencyResponse.builder()
                    .code("CNY")
                    .name("Китайский юань")
                    .minorUnit(2)
                    .exchangeAllowed(true)
                    .build()
    );

    public List<CurrencyResponse> findAll() {
        return currencies;
    }

    public CurrencyResponse findByCode(String code) {

        return currencies.stream()
                .filter(currency ->
                        currency.getCode().equalsIgnoreCase(code))
                .findFirst()
                .orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Currency",
                                code
                        ));
    }
}