package com.example.api.client;

import com.example.api.util.ApiUtils;
import io.restassured.response.Response;

import java.util.Collections;
import java.util.Map;

public class ApiClient {
    private final String baseUri;

    public ApiClient(String baseUri) {
        this.baseUri = baseUri;
    }

    public Response get(String endpoint, Map<String, ?> queryParameters) {
        Map<String, ?> parameters = queryParameters == null
                ? Collections.emptyMap()
                : queryParameters;
        return ApiUtils.createRequestSpecification(baseUri)
                .queryParams(parameters)
                .when()
                .get(endpoint);
    }

    public Response post(String endpoint, Object requestBody) {
        return ApiUtils.createRequestSpecification(baseUri)
                .body(requestBody)
                .when()
                .post(endpoint);
    }

    public Response put(String endpoint, Object requestBody) {
        return ApiUtils.createRequestSpecification(baseUri)
                .body(requestBody)
                .when()
                .put(endpoint);
    }

    public Response delete(String endpoint) {
        return ApiUtils.createRequestSpecification(baseUri)
                .when()
                .delete(endpoint);
    }
}
