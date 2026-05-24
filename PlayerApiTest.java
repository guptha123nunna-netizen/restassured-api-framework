package com.api.tests;

import com.api.endpoints.ApiEndpoints;
import com.api.models.PlayerRequest;
import com.api.utils.RequestSpecFactory;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

/**
 * PlayerApiTest — REST Assured tests for Player API endpoints.
 * Validates:
 *   - HTTP status codes
 *   - Response body field values and types
 *   - JSON schema structure
 *   - Negative scenarios (404, 400, 401)
 * Running API tests before UI regression catches backend contract
 * breaks early — preventing defect leakage into later STLC phases.
 */
public class PlayerApiTest {

    private io.restassured.specification.RequestSpecification spec;

    @BeforeClass
    public void setup() {
        spec = RequestSpecFactory.getAuthenticatedSpec();
    }

    @Test(priority = 1, description = "GET /players — verify 200 and response structure")
    public void testGetAllPlayers() {
        given(spec)
            .when()
                .get(ApiEndpoints.PLAYERS)
            .then()
                .statusCode(200)
                .body("players", notNullValue())           // players array exists
                .body("players.size()", greaterThan(0))    // at least one player returned
                .body("players[0].playerId", notNullValue()) // each player has an ID
                .body("players[0].email", notNullValue());
    }

    @Test(priority = 2, description = "GET /players/{id} — verify correct player data returned")
    public void testGetPlayerById() {
        String playerId = "PLR-001";

        given(spec)
            .when()
                .get(String.format(ApiEndpoints.PLAYER_BY_ID, playerId))
            .then()
                .statusCode(200)
                .body("playerId", equalTo(playerId))
                .body("firstName", notNullValue())
                .body("email", containsString("@"));
    }

    @Test(priority = 3, description = "GET /players/{id} — verify 404 for non-existent player")
    public void testGetPlayerNotFound() {
        // Negative test: ensures API returns proper 404, not a 500 server error
        given(spec)
            .when()
                .get(String.format(ApiEndpoints.PLAYER_BY_ID, "INVALID-999"))
            .then()
                .statusCode(404)
                .body("error", equalTo("Player not found"));
    }

    @Test(priority = 4, description = "POST /players — verify player creation returns 201")
    public void testCreatePlayer() {
        PlayerRequest newPlayer = new PlayerRequest(
                "PLR-NEW-01", "Test", "User", "testuser@qa.com", "GBP"
        );

        Response response =
            given(spec)
                .body(newPlayer)
            .when()
                .post(ApiEndpoints.PLAYERS)
            .then()
                .statusCode(201)
                .body("playerId", notNullValue())
                .body("email", equalTo("testuser@qa.com"))
                .extract().response();

        // Extract created ID for use in subsequent tests if needed
        String createdId = response.jsonPath().getString("playerId");
        Assert.assertNotNull(createdId, "Created player should have an ID");
    }

    @Test(priority = 5, dataProvider = "invalidPlayerData",
          description = "POST /players — verify 400 for invalid input data")
    public void testCreatePlayerValidation(String firstName, String email, String expectedError) {
        PlayerRequest invalidPlayer = new PlayerRequest(null, firstName, "Test", email, "GBP");

        given(spec)
            .body(invalidPlayer)
        .when()
            .post(ApiEndpoints.PLAYERS)
        .then()
            .statusCode(400)
            .body("error", containsString(expectedError));
    }

    @DataProvider(name = "invalidPlayerData")
    public Object[][] invalidPlayerData() {
        return new Object[][] {
            // firstName, email, expected error fragment
            { "",      "valid@test.com", "firstName is required" },
            { "Valid", "not-an-email",   "invalid email format"  },
            { "Valid", "",               "email is required"     },
        };
    }

    @Test(priority = 6, description = "GET /players — verify 401 when no auth token provided")
    public void testUnauthorisedAccess() {
        // Uses public spec (no auth header) — should return 401
        given(RequestSpecFactory.getPublicSpec())
            .when()
                .get(ApiEndpoints.PLAYERS)
            .then()
                .statusCode(401)
                .body("error", equalTo("Unauthorised"));
    }
}
