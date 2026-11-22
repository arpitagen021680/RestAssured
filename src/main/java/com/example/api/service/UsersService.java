package com.example.api.service;

import com.example.api.client.ApiClient;
import io.restassured.response.Response;

import java.util.Map;

public class UsersService {
    private final ApiClient apiClient;
    private final String endpoint;

    public UsersService(ApiClient apiClient, String endpoint) {
        this.apiClient = apiClient;
        this.endpoint = endpoint;
    }

    public Response getUsers(Map<String, ?> queryParameters) {
        return apiClient.get(endpoint, queryParameters);
    }
}
