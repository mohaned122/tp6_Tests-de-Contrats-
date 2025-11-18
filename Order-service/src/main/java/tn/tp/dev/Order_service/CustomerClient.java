package tn.tp.dev.Order_service;

import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class CustomerClient {
    private final WebClient webClient = WebClient.create("http://localhost:8082");


    public Mono<client> getCustomer(String id) {
        return webClient.get()
                .uri("/customers/{id}", id)
                .retrieve()
                .bodyToMono(client.class);
    }
}