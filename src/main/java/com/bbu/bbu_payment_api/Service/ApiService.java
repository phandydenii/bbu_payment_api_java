package com.bbu.bbu_payment_api.Service;

import com.bbu.bbu_payment_api.Entity.Req.AuthWeBillReq;
import com.bbu.bbu_payment_api.Entity.Res.AuthWeBillRes;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class ApiService {
    private final WebClient webClient;
    private String token;

    public ApiService(WebClient webClient) {
        this.webClient = webClient;
    }

    public AuthWeBillRes isAuthenticate(AuthWeBillReq authWeBillReq) {
        try {
            AuthWeBillRes res = new AuthWeBillRes();
            // Send POST request and get full response
            ResponseEntity<AuthWeBillRes> response = webClient.post().uri("/api/bbu/app-pay/v1/auth/token").bodyValue(authWeBillReq).retrieve().toEntity(AuthWeBillRes.class).block();
            if (response != null && response.getStatusCode().is2xxSuccessful()) {
                token = response.getBody() != null ? response.getBody().getData().access_token : null;
                res.data = response.getBody().getData();
                return res;
            }
            return null;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // Returns a Mono<Boolean> asynchronously
    public Mono<Boolean> authenticateAsync(String client_id, String secret_id) {
        AuthWeBillReq body = new AuthWeBillReq(
                client_id,
                secret_id
        );

        return webClient.post().uri("/auth/token").bodyValue(body).retrieve().bodyToMono(AuthWeBillRes.class)  // decode JSON asynchronously
                .map(authResponse -> {
                    token = authResponse.getData().access_token; // store token
                    return true;                     // successful
                }).onErrorReturn(false);               // return false if error
    }

    public Object sendPostWithHeader(Object body, String token) {

        return webClient.post().uri("/posts") // API endpoint
                .header(
                        "Authorization",
                        "Bearer " + token
                ).bodyValue(body) // request body
                .retrieve().bodyToMono(Object.class) // decode JSON to Java object
                .block(); // synchronous call
    }
}