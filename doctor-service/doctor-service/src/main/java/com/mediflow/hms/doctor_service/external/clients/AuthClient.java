package com.mediflow.hms.doctor_service.external.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.UUID;

@FeignClient(name = "AUTH-SERVICE")
public interface AuthClient {
    @PatchMapping("/{id}/disable")
    void disableAccount(@PathVariable("id") UUID authUserId);
}
