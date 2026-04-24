package com.nexusdocs.common.exception;

/**
 * Thrown when an authenticated user does not have sufficient permissions.
 * Results in HTTP 403.
 */
public class ForbiddenException extends RuntimeException {

    public ForbiddenException(String message) {
        super(message);
    }
}
