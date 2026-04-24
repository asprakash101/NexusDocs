package com.nexusdocs.common.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

/**
 * Generic API response wrapper used by all NexusDocs microservices.
 *
 * @param <T> the type of the response payload
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class BaseResponse<T> {

    /** Whether the request was successful. */
    private boolean success;

    /** Human-readable message (optional). */
    private String message;

    /** Response payload — null on error responses. */
    private T data;

    /** ISO-8601 timestamp of when the response was generated. */
    @Builder.Default
    private Instant timestamp = Instant.now();

    // ── Factory helpers ─────────────────────────────────────────────────

    /**
     * Create a successful response with data.
     */
    public static <T> BaseResponse<T> success(T data) {
        return BaseResponse.<T>builder()
                .success(true)
                .data(data)
                .build();
    }

    /**
     * Create a successful response with data and a message.
     */
    public static <T> BaseResponse<T> success(T data, String message) {
        return BaseResponse.<T>builder()
                .success(true)
                .message(message)
                .data(data)
                .build();
    }

    /**
     * Create an error response (no payload).
     */
    public static <T> BaseResponse<T> error(String message) {
        return BaseResponse.<T>builder()
                .success(false)
                .message(message)
                .build();
    }
}
