package com.api.endpoints;

/**
 * ApiEndpoints — single source of truth for all API paths.
 * If an endpoint path changes, update here only — no hunting through test files.
 * Use String.format() to inject path parameters: String.format(PLAYER_BY_ID, playerId)
 */
public class ApiEndpoints {

    // Player endpoints
    public static final String PLAYERS          = "/api/v1/players";
    public static final String PLAYER_BY_ID     = "/api/v1/players/%s";

    // KYC endpoints
    public static final String KYC_STATUS       = "/api/v1/kyc/%s/status";
    public static final String KYC_DOCUMENTS    = "/api/v1/kyc/%s/documents";

    // Payment endpoints
    public static final String DEPOSITS         = "/api/v1/payments/deposits";
    public static final String DEPOSIT_BY_ID    = "/api/v1/payments/deposits/%s";
    public static final String WITHDRAWALS      = "/api/v1/payments/withdrawals";

    // Bonus endpoints
    public static final String BONUSES          = "/api/v1/bonuses";
    public static final String PLAYER_BONUSES   = "/api/v1/players/%s/bonuses";
}
