package com.example.api;

import com.example.api.client.ApiClient;
import com.example.api.service.UsersService;
import com.example.api.testdata.TestData;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.Collections;
import java.util.List;

public class UsersApiTest {
    private UsersService usersService;

    @BeforeClass
    public void setUp() {
        ApiClient apiClient = new ApiClient(TestData.getRequiredProperty("api.base.url"));
        usersService = new UsersService(
                apiClient,
                TestData.getRequiredProperty("users.endpoint"));
    }

    @Test
    public void getUsersReturnsAListOfUsers() {
        Response response = usersService.getUsers(Collections.emptyMap());

        Assert.assertEquals(
                response.statusCode(),
                Integer.parseInt(TestData.getRequiredProperty("expected.status.code")),
                "Unexpected status code. Response body: " + response.asString());

        List<?> users = response.jsonPath().getList("$");
        Assert.assertNotNull(users, "Expected the response body to be a JSON array");
        Assert.assertFalse(users.isEmpty(), "Expected the users response to contain at least one user");
    }
}
