package com.mediflow.hms.api_gateway.util;

import java.util.List;

public class Routes {
    public static final List<String> PUBLIC_ENDPOINTS = List.of(
            "/api/v1/auth/login",
            "/api/v1/auth/register"
            ,"/api/v1/auth/refresh"
    );
}
