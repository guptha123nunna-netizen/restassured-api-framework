package com.api.models;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * PlayerRequest — POJO for Player API request body.
 * Jackson serialises this to JSON automatically.
 * @JsonIgnoreProperties(ignoreUnknown=true) — safe for partial response mapping
 * (future API fields won't break existing tests).
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PlayerRequest {
    private String playerId;
    private String firstName;
    private String lastName;
    private String email;
    private String currency;

    // Builder pattern for clean test data setup
    public PlayerRequest(String playerId, String firstName, String lastName, String email, String currency) {
        this.playerId  = playerId;
        this.firstName = firstName;
        this.lastName  = lastName;
        this.email     = email;
        this.currency  = currency;
    }

    // Getters — required by Jackson for serialisation
    public String getPlayerId()  { return playerId; }
    public String getFirstName() { return firstName; }
    public String getLastName()  { return lastName; }
    public String getEmail()     { return email; }
    public String getCurrency()  { return currency; }
}
