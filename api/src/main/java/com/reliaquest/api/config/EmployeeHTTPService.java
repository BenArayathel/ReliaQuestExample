package com.reliaquest.api.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class EmployeeHTTPService {

    private final RestClient restClient;

    public EmployeeHTTPService(RestClient.Builder restClientBuilder) {
        this.restClient = restClientBuilder.baseUrl("http://localhost:8112/api/v1").build();
    }

    @Bean
    public RestClient getRestClient() {
        return this.restClient;
    }
}
