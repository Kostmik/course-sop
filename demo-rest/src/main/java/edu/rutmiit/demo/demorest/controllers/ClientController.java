package edu.rutmiit.demo.demorest.controllers;

import edu.rutmiit.demo.booksapicontract.dto.*;
import edu.rutmiit.demo.booksapicontract.endpoints.ClientApi;
import edu.rutmiit.demo.demorest.assemblers.ClientModelAssembler;
import edu.rutmiit.demo.demorest.assemblers.ExchangeModelAssembler;
import edu.rutmiit.demo.demorest.service.ClientService;
import edu.rutmiit.demo.demorest.service.ExchangeService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.web.PagedResourcesAssembler;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.PagedModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ClientController implements ClientApi {

    private final ClientService clientService;
    private final ExchangeService exchangeService;
    private final ClientModelAssembler clientModelAssembler;
    private final ExchangeModelAssembler exchangeModelAssembler;
    private final PagedResourcesAssembler<ClientResponse> pagedClientsAssembler;
    private final PagedResourcesAssembler<ExchangeResponse> pagedExchangesAssembler;

    public ClientController(
            ClientService clientService,
            ExchangeService exchangeService,
            ClientModelAssembler clientModelAssembler,
            ExchangeModelAssembler exchangeModelAssembler,
            PagedResourcesAssembler<ClientResponse> pagedClientsAssembler,
            PagedResourcesAssembler<ExchangeResponse> pagedExchangesAssembler
    ) {
        this.clientService = clientService;
        this.exchangeService = exchangeService;
        this.clientModelAssembler = clientModelAssembler;
        this.exchangeModelAssembler = exchangeModelAssembler;
        this.pagedClientsAssembler = pagedClientsAssembler;
        this.pagedExchangesAssembler = pagedExchangesAssembler;
    }

    @Override
    public PagedModel<EntityModel<ClientResponse>> getAllClients(int page, int size) {

        PagedResponse<ClientResponse> paged = clientService.findAllClients(page, size);

        Page<ClientResponse> springPage = new PageImpl<>(
                paged.content(),
                PageRequest.of(paged.pageNumber(), paged.pageSize()),
                paged.totalElements()
        );

        return pagedClientsAssembler.toModel(springPage, clientModelAssembler);
    }

    @Override
    public EntityModel<ClientResponse> getClientById(Long id) {
        return clientModelAssembler.toModel(clientService.findById(id));
    }

    @Override
    public PagedModel<EntityModel<ClientResponse>> searchClients(String query, int page, int size) {

        PagedResponse<ClientResponse> paged =
                clientService.search(query, page, size);

        Page<ClientResponse> springPage = new PageImpl<>(
                paged.content(),
                PageRequest.of(paged.pageNumber(), paged.pageSize()),
                paged.totalElements()
        );

        return pagedClientsAssembler.toModel(springPage, clientModelAssembler);
    }

    @Override
    public ResponseEntity<EntityModel<ClientResponse>> createClient(ClientRequest request) {

        ClientResponse created = clientService.create(request);

        EntityModel<ClientResponse> model = clientModelAssembler.toModel(created);

        return ResponseEntity
                .created(model.getRequiredLink("self").toUri())
                .body(model);
    }

    @Override
    public EntityModel<ClientResponse> updateClient(Long id, ClientRequest request) {
        return clientModelAssembler.toModel(clientService.update(id, request));
    }

    @Override
    public EntityModel<ClientResponse> patchClient(Long id, PatchClientRequest request) {
        return clientModelAssembler.toModel(clientService.patchClient(id, request));
    }

    @Override
    public void deleteClient(Long id) {
        clientService.delete(id);
    }

    @Override
    public PagedModel<EntityModel<ExchangeResponse>> getExchangesByClient(Long id, int page, int size) {

        clientService.findById(id);

        PagedResponse<ExchangeResponse> paged =
                exchangeService.findAllExchanges(id, null, null, page, size);

        Page<ExchangeResponse> springPage = new PageImpl<>(
                paged.content(),
                PageRequest.of(paged.pageNumber(), paged.pageSize()),
                paged.totalElements()
        );

        return pagedExchangesAssembler.toModel(springPage, exchangeModelAssembler);
    }
}