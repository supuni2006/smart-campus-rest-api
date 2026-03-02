package com.smartcampus.config;

import org.glassfish.jersey.server.ResourceConfig;

public class ApiApplication extends ResourceConfig {
    public ApiApplication() {
        // Auto-detect all resources in this package
        packages("com.smartcampus.resources");
    }
}