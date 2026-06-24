package edu.rutmiit.demo.demorest.assemblers;

import edu.rutmiit.demo.booksapicontract.dto.ClientResponse;
import edu.rutmiit.demo.demorest.controllers.ClientController;
import edu.rutmiit.demo.demorest.controllers.ExchangeController;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class ClientModelAssembler implements RepresentationModelAssembler<ClientResponse, EntityModel<ClientResponse>> {

    @Override
    public EntityModel<ClientResponse> toModel(ClientResponse client) {

        EntityModel<ClientResponse> model = EntityModel.of(
                client,
                linkTo(methodOn(ClientController.class)
                        .getClientById(client.getId()))
                        .withSelfRel(),

                linkTo(methodOn(ClientController.class)
                        .getAllClients(0, 20))
                        .withRel("clients")
        );

        model.add(
                linkTo(methodOn(ExchangeController.class)
                        .getExchanges(client.getId(), null, null, 0, 20))
                        .withRel("exchanges")
        );

        return model;
    }
}