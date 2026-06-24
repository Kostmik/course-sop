package edu.rutmiit.demo.grpcanalytics.service;

import edu.rutmiit.demo.grpc.AnalyzeExchangeRequest;
import edu.rutmiit.demo.grpc.AnalyzeExchangeResponse;
import edu.rutmiit.demo.grpc.ExchangeAnalyticsGrpc;
import io.grpc.stub.StreamObserver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * gRPC сервис аналитики обменов валют (Exchange Analytics).
 *
 * Unary RPC:
 *  request → response
 */
public class ExchangeAnalyticsServiceImpl
        extends ExchangeAnalyticsGrpc.ExchangeAnalyticsImplBase {

    private static final Logger log =
            LoggerFactory.getLogger(ExchangeAnalyticsServiceImpl.class);

    @Override
    public void analyzeExchange(
            AnalyzeExchangeRequest request,
            StreamObserver<AnalyzeExchangeResponse> responseObserver
    ) {

        log.info("gRPC запрос: exchangeId={}, clientId={}, currency={}, amount={}, rate={}, operation={}",
                request.getExchangeId(),
                request.getClientId(),
                request.getCurrencyCode(),
                request.getAmount(),
                request.getRate(),
                request.getOperationType()
        );

        // ─── бизнес-логика (демо) ─────────────────────────────

        double marketRate = calculateMarketRate(request.getCurrencyCode());
        double spread = calculateSpread(request.getRate(), marketRate);
        double deviation = calculateDeviation(request.getRate(), marketRate);
        boolean profitable = spread > 0;
        String trend = classifyTrend(deviation);

        // ─── ответ ────────────────────────────────────────────

        AnalyzeExchangeResponse response =
                AnalyzeExchangeResponse.newBuilder()
                        .setMarketRate(marketRate)
                        .setSpread(spread)
                        .setDeviationPercent(deviation)
                        .setProfitable(profitable)
                        .setMarketTrend(trend)
                        .build();

        log.info("gRPC ответ: exchangeId={}, marketRate={}, spread={}, deviation={}, profitable={}, trend={}",
                request.getExchangeId(),
                marketRate,
                spread,
                deviation,
                profitable,
                trend
        );

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    // ─── demo logic ─────────────────────────────────────────────

    private double calculateMarketRate(String currencyCode) {
        return switch (currencyCode == null ? "" : currencyCode.toUpperCase()) {
            case "USD" -> 92.5;
            case "EUR" -> 100.0;
            case "GBP" -> 110.0;
            default -> 90.0;
        };
    }

    private double calculateSpread(Double clientRate, double marketRate) {
        if (clientRate == null) return 0.0;
        return marketRate - clientRate;
    }

    private double calculateDeviation(Double clientRate, double marketRate) {
        if (clientRate == null || marketRate == 0) return 0.0;
        return ((marketRate - clientRate) / marketRate) * 100.0;
    }

    private String classifyTrend(double deviation) {
        if (deviation > 2) return "OVERVALUED";
        if (deviation < -2) return "UNDERVALUED";
        return "STABLE";
    }
}