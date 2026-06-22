package com.mediflow.hms.patient_service.response;

import com.mediflow.hms.patient_service.utils.Constants;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ApiResponse<T> {
    private LocalDateTime timeStamp;
    private String message;
    private T data;
    private ErrorResponse errorResponse;

    public ApiResponse(T data){
        this.timeStamp = LocalDateTime.now();
        this.message = Constants.API_RESPONSE;
        this.data = data;
    }

    public ApiResponse(ErrorResponse error){
        this.timeStamp = LocalDateTime.now();
        this.message = Constants.ERROR_RESPONSE;
        this.errorResponse = error;
    }

}
