package edu.rutmiit.demo.demorest.graphql.fetcher;

import com.netflix.graphql.dgs.*;
import edu.rutmiit.demo.booksapicontract.dto.*;
import edu.rutmiit.demo.demorest.graphql.types.CreateExchangeInputGql;
import edu.rutmiit.demo.demorest.graphql.types.UpdateExchangeInputGql;
import edu.rutmiit.demo.demorest.service.ExchangeService;

@DgsComponent
public class ExchangeDataFetcher {

    private final ExchangeService exchangeService;

    public ExchangeDataFetcher(
            ExchangeService exchangeService
    ) {
        this.exchangeService = exchangeService;
    }

    @DgsQuery
    public ExchangeResponse exchangeById(
            @InputArgument String id
    ) {

        return exchangeService.findExchangeById(
                Long.parseLong(id)
        );
    }

    @DgsQuery
    public PagedResponse<ExchangeResponse> exchanges(

            @InputArgument String clientId,

            @InputArgument String currencyCode,

            @InputArgument String operationType,

            @InputArgument Integer page,

            @InputArgument Integer size
    ) {

        return exchangeService.findAllExchanges(

                clientId != null
                        ? Long.parseLong(clientId)
                        : null,

                currencyCode,

                operationType,

                page != null
                        ? page
                        : 0,

                size != null
                        ? size
                        : 10
        );
    }

    @DgsMutation
    public ExchangeResponse createExchange(
            @InputArgument CreateExchangeInputGql input
    ) {

        return exchangeService.createExchange(

                new ExchangeRequest(

                        Long.parseLong(
                                String.valueOf(
                                        input.clientId()
                                )
                        ),

                        input.currencyCode(),

                        input.amount(),

                        input.operationType()
                )
        );
    }

    @DgsMutation
    public ExchangeResponse updateExchange(

            @InputArgument String id,

            @InputArgument UpdateExchangeInputGql input
    ) {

        return exchangeService.updateExchange(

                Long.parseLong(id),

                new UpdateExchangeRequest(

                        input.clientId() != null
                                ? Long.parseLong(
                                String.valueOf(
                                        input.clientId()
                                )
                        )
                                : null,

                        input.currencyCode(),

                        input.amount(),

                        input.operationType()
                )
        );
    }

    @DgsMutation
    public String deleteExchange(
            @InputArgument String id
    ) {

        exchangeService.deleteExchange(
                Long.parseLong(id)
        );

        return id;
    }
}