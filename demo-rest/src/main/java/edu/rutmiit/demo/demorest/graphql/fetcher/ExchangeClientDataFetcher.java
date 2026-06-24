package edu.rutmiit.demo.demorest.graphql.fetcher;

import com.netflix.graphql.dgs.DgsComponent;
import com.netflix.graphql.dgs.DgsData;
import com.netflix.graphql.dgs.DgsDataFetchingEnvironment;
import edu.rutmiit.demo.booksapicontract.dto.ClientResponse;
import edu.rutmiit.demo.booksapicontract.dto.ExchangeResponse;

@DgsComponent
public class ExchangeClientDataFetcher {

    @DgsData(
            parentType = "Exchange",
            field = "client"
    )
    public ClientResponse client(
            DgsDataFetchingEnvironment dfe
    ) {

        ExchangeResponse exchange = dfe.getSource();

        return exchange.getClient();
    }
}