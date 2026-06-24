package edu.rutmiit.demo.demorest.graphql.fetcher;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsData;
import com.netflix.graphql.dgs.DgsDataFetchingEnvironment;
import edu.rutmiit.demo.booksapicontract.dto.ClientResponse;
import edu.rutmiit.demo.booksapicontract.dto.ExchangeResponse;
import edu.rutmiit.demo.demorest.service.ExchangeService;

import java.util.List;

@DgsComponent
public class ClientExchangesDataFetcher {

    private final ExchangeService exchangeService;

    public ClientExchangesDataFetcher(
            ExchangeService exchangeService
    ) {
        this.exchangeService = exchangeService;
    }

    @DgsData(
            parentType = "Client",
            field = "exchanges"
    )
    public List<ExchangeResponse> exchanges(
            DgsDataFetchingEnvironment dfe
    ) {

        ClientResponse client = dfe.getSource();

        return exchangeService
                .findAllExchanges(
                        client.getId(),
                        null,
                        null,
                        0,
                        Integer.MAX_VALUE
                )
                .content();
    }
}