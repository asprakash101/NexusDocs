package com.nexusdocs.common.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/**
 * Represents the claims extracted from a validated JWT token.
 *
 * Every authenticated request flowing through the API Gateway or
 * inter-service calls will carry these claims as a security context.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class JWTClaims {

    /** Unique identifier of the authenticated user. */
    private String userId;

    /** Tenant / organisation the user belongs to. */
    private String tenantId;

    /** Email address of the authenticated user. */
    private String email;

    /** Display name of the user. */
    private String name;

    /** Roles assigned to the user (e.g. ADMIN, USER). */
    private List<String> roles;
}
