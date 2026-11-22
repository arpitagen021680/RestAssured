package com.example.api.util;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public final class ApiUtils {
    private ApiUtils() {
    }

    public static RequestSpecification createRequestSpecification(String baseUri) {
        return new RequestSpecBuilder()
                .setBaseUri(baseUri)
                .setAccept("application/json")
                .setContentType("application/json")
                .build();
    }
}
