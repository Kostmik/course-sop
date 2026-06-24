package edu.rutmiit.demo.demorest.controllers;

import edu.rutmiit.demo.booksapicontract.dto.CurrencyResponse;
import edu.rutmiit.demo.booksapicontract.endpoints.CurrencyApi;
import edu.rutmiit.demo.demorest.service.CurrencyService;
import org.springframework.hateoas.EntityModel;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@RestController
public class CurrencyController implements CurrencyApi {

    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @Override
    public List<EntityModel<CurrencyResponse>> getCurrencies() {

        return currencyService.findAll().stream()
                .map(currency -> EntityModel.of(
                        currency,
                        linkTo(methodOn(CurrencyController.class)
                                .getCurrencyByCode(currency.getCode()))
                                .withSelfRel()
                ))
                .toList();
    }

    @Override
    public EntityModel<CurrencyResponse> getCurrencyByCode(String code) {

        CurrencyResponse currency = currencyService.findByCode(code);

        return EntityModel.of(
                currency,
                linkTo(methodOn(CurrencyController.class).getCurrencies()).withRel("currencies")
        );
    }
}
