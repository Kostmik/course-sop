package edu.rutmiit.demo.demorest.assemblers;

import edu.rutmiit.demo.booksapicontract.dto.ExchangeResponse;
import edu.rutmiit.demo.demorest.controllers.ClientController;
import edu.rutmiit.demo.demorest.controllers.ExchangeController;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.server.RepresentationModelAssembler;
import org.springframework.stereotype.Component;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Component
public class ExchangeModelAssembler implements RepresentationModelAssembler<ExchangeResponse, EntityModel<ExchangeResponse>> {

    @Override
    public EntityModel<ExchangeResponse> toModel(ExchangeResponse exchange) {

        EntityModel<ExchangeResponse> model = EntityModel.of(
                exchange,
                linkTo(methodOn(ExchangeController.class)
                        .getExchangeById(exchange.getId()))
                        .withSelfRel(),

                linkTo(methodOn(ExchangeController.class)
                        .getExchanges(null, null, null, 0, 20))
                        .withRel("exchanges")
        );

        if (exchange.getClient() != null) {
            model.add(
                    linkTo(methodOn(ClientController.class)
                            .getClientById(exchange.getClient().getId()))
                            .withRel("client")
            );
        }

        return model;
    }
}
