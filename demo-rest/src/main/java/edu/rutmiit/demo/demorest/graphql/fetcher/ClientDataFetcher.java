package edu.rutmiit.demo.demorest.graphql.fetcher;

import com.netflix.graphql.dgs.*;
import edu.rutmiit.demo.booksapicontract.dto.ClientRequest;
import edu.rutmiit.demo.booksapicontract.dto.ClientResponse;
import edu.rutmiit.demo.demorest.graphql.types.CreateClientInputGql;
import edu.rutmiit.demo.demorest.graphql.types.UpdateClientInputGql;
import edu.rutmiit.demo.demorest.service.ClientService;

import java.util.List;

@DgsComponent
public class ClientDataFetcher {

    private final ClientService clientService;

    public ClientDataFetcher(
            ClientService clientService
    ) {
        this.clientService = clientService;
    }

    @DgsQuery
    public List<ClientResponse> clients(
            @InputArgument Integer page,
            @InputArgument Integer size
    ) {

        int pageNumber = page != null ? page : 0;
        int pageSize = size != null ? size : 10;

        return clientService
                .findAllClients(
                        pageNumber,
                        pageSize
                )
                .content();
    }

    @DgsQuery
    public ClientResponse clientById(
            @InputArgument String id
    ) {
        return clientService.findById(
                Long.parseLong(id)
        );
    }

    @DgsMutation
    public ClientResponse createClient(
            @InputArgument CreateClientInputGql input
    ) {

        return clientService.create(
                new ClientRequest(
                        input.firstName(),
                        input.lastName(),
                        input.email(),
                        null,
                        input.birthDate(),
                        null
                )
        );
    }

    @DgsMutation
    public ClientResponse updateClient(
            @InputArgument String id,
            @InputArgument UpdateClientInputGql input
    ) {

        return clientService.update(
                Long.parseLong(id),

                new ClientRequest(
                        input.firstName(),
                        input.lastName(),
                        input.email(),
                        null,
                        input.birthDate(),
                        null
                )
        );
    }

    @DgsMutation
    public String deleteClient(
            @InputArgument String id
    ) {

        clientService.delete(
                Long.parseLong(id)
        );

        return id;
    }
}