package edu.rutmiit.demo.demorest.controllers;

import edu.rutmiit.demo.booksapicontract.dto.*;
import edu.rutmiit.demo.booksapicontract.endpoints.ExchangeApi;
import edu.rutmiit.demo.demorest.assemblers.ExchangeModelAssembler;
import edu.rutmiit.demo.demorest.service.ExchangeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ExchangeController implements ExchangeApi {

    private final ExchangeService exchangeService;
    private final ExchangeModelAssembler exchangeModelAssembler;
    private final PagedResourcesAssembler<ExchangeResponse> pagedResourcesAssembler;

    public ExchangeController(
            ExchangeService exchangeService,
            ExchangeModelAssembler exchangeModelAssembler,
            PagedResourcesAssembler<ExchangeResponse> pagedResourcesAssembler
    ) {
        this.exchangeService = exchangeService;
        this.exchangeModelAssembler = exchangeModelAssembler;
        this.pagedResourcesAssembler = pagedResourcesAssembler;
    }

    @Override
    public EntityModel<ExchangeResponse> getExchangeById(Long id) {
        return exchangeModelAssembler.toModel(exchangeService.findExchangeById(id));
    }

    @Override
    public PagedModel<EntityModel<ExchangeResponse>> getExchanges(
            Long clientId,
            String currencyCode,
            String operationType,
            int page,
            int size
    ) {
        PagedResponse<ExchangeResponse> paged =
                exchangeService.findAllExchanges(clientId, currencyCode, operationType, page, size);

        Page<ExchangeResponse> springPage = new PageImpl<>(
                paged.content(),
                PageRequest.of(paged.pageNumber(), paged.pageSize()),
                paged.totalElements()
        );

        return pagedResourcesAssembler.toModel(springPage, exchangeModelAssembler);
    }

    @Override
    public ResponseEntity<EntityModel<ExchangeResponse>> createExchange(ExchangeRequest request) {

        ExchangeResponse created = exchangeService.createExchange(request);

        EntityModel<ExchangeResponse> model = exchangeModelAssembler.toModel(created);

        return ResponseEntity
                .created(model.getRequiredLink("self").toUri())
                .body(model);
    }

    @Override
    public EntityModel<ExchangeResponse> updateExchange(Long id, UpdateExchangeRequest request) {
        return exchangeModelAssembler.toModel(exchangeService.updateExchange(id, request));
    }

    @Override
    public EntityModel<ExchangeResponse> patchExchange(Long id, PatchExchangeRequest request) {
        return exchangeModelAssembler.toModel(exchangeService.patch(id, request));
    }

    @Override
    public void deleteExchange(Long id) {
        exchangeService.deleteExchange(id);
    }

    @Override
    public List<EntityModel<ExchangeSummaryResponse>> getAllExchangesSummary() {

        return exchangeService.findAllSummary().stream()
                .map(summary -> EntityModel.of(summary))
                .toList();
    }
}