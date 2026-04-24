package com.nexusdocs.common.exception;

/**
 * Thrown when authentication fails or a token is invalid/expired.
 * Results in HTTP 401.
 */
public class UnauthorizedException extends RuntimeException {

    public UnauthorizedException(String message) {
        super(message);
    }
}
