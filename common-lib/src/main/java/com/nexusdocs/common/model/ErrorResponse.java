package com.nexusdocs.common.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;
import java.util.Map;

/**
 * Structured error response returned when an API request fails.
 *
 * This augments {@link BaseResponse} with richer error details such as an
 * error code, field-level validation errors, and a trace ID for debugging.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    /** HTTP status code. */
    private int status;

    /** Machine-readable error code (e.g. "AUTH_TOKEN_EXPIRED"). */
    private String errorCode;

    /** Human-readable error message. */
    private String message;

    /** Detailed field-level validation errors. Key = field name, Value = error messages. */
    private Map<String, List<String>> fieldErrors;

    /** Distributed trace ID for correlating logs. */
    private String traceId;

    /** Path of the request that triggered this error. */
    private String path;

    /** ISO-8601 timestamp of when the error occurred. */
    @Builder.Default
    private Instant timestamp = Instant.now();
}
