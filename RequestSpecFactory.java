package com.api.utils;

import com.api.config.ApiConfig;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

/**
 * RequestSpecFactory builds reusable RequestSpecification objects.
 * Without this, every test would repeat: baseUrl, headers, content-type, auth.
 * With this, tests just call given(spec).when().get(endpoint) — clean and DRY.
 */
public class RequestSpecFactory {

    public static RequestSpecification getAuthenticatedSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ApiConfig.getBaseUrl())
                .setContentType(ContentType.JSON)
                .addHeader("Authorization", "Bearer " + ApiConfig.getAuthToken())
                .addHeader("Accept", "application/json")
                .log(LogDetail.ALL) // Logs all request details — useful for debugging failures
                .build();
    }

    public static RequestSpecification getPublicSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(ApiConfig.getBaseUrl())
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();
    }
}
