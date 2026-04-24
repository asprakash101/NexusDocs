package com.nexusdocs.common;

/**
 * Marker class for the common-lib module.
 *
 * <p>This is NOT a Spring Boot application — common-lib is a shared library.
 * This class exists so that consuming services can use
 * {@code @ComponentScan(basePackageClasses = CommonLibMarker.class)} to
 * automatically pick up shared components (e.g. the GlobalExceptionHandler)
 * from this library.</p>
 */
public final class CommonLibMarker {

    private CommonLibMarker() {
        // Utility class — prevent instantiation
    }
}
