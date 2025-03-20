package com.marksandspencer.es.webservice.logging;

import io.micronaut.core.annotation.Order;
import io.micronaut.core.order.Ordered;
import io.micronaut.http.HttpRequest;
import io.micronaut.http.MutableHttpResponse;
import io.micronaut.http.annotation.Filter;
import io.micronaut.http.filter.HttpServerFilter;
import io.micronaut.http.filter.ServerFilterChain;
import jakarta.inject.Singleton;
import org.reactivestreams.Publisher;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import reactor.core.publisher.Mono;

import java.util.UUID;

@Singleton
@Order(Ordered.HIGHEST_PRECEDENCE)
@Filter(value = "/api/locations/v1/**")
public class LogbackAccessFilter implements HttpServerFilter {

    private static final Logger accessLogger = (Logger) LoggerFactory.getLogger("HTTP_ACCESS_LOGGER");

    private static final String TRANSACTION_ID_HEADER = "x-transaction-id";

    @Override
    public Publisher<MutableHttpResponse<?>> doFilter(final HttpRequest<?> request, final ServerFilterChain chain) {

        String transactionId = request.getHeaders().contains(TRANSACTION_ID_HEADER) ? request.getHeaders().get(TRANSACTION_ID_HEADER) : UUID.randomUUID().toString().replace("-", "").toUpperCase();
        request.setAttribute(TRANSACTION_ID_HEADER, transactionId);

        long startTime = System.currentTimeMillis();

        return Mono.from(chain.proceed(request))
                .doOnNext(response -> {
                    long duration = (System.currentTimeMillis() - startTime);
                    response.getHeaders().add(TRANSACTION_ID_HEADER, transactionId);
                    accessLogger.info("time={}, status_code={}, requested_url={}, remote_host={}, duration={}, x_transaction_id={}, app=es-location-service-webservice-aop",
                            System.currentTimeMillis(),
                            response.getStatus().getCode(),
                            request.getMethodName() + " " + request.getUri(),
                            request.getRemoteAddress().getHostString(),
                            duration,
                            response.getHeaders().get(TRANSACTION_ID_HEADER)
                    );
                });
    }
}
