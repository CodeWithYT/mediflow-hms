package com.mediflow.hms.auth_service.common.response;

import lombok.*;

import java.time.OffsetDateTime;
import java.util.List;

@Getter
@Setter
@Builder
public class ErrorResponse {
    private OffsetDateTime timeStamp;
    private int status;
    private String error;
    private String message;
    private String path;
}
