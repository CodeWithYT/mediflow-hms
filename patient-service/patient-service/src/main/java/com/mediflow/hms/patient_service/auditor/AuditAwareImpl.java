package com.mediflow.hms.patient_service.auditor;

import com.mediflow.hms.patient_service.security.CurrentUserProvider;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.AuditorAware;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.UUID;

@Component("auditorProvider")
@RequiredArgsConstructor
public class AuditAwareImpl implements AuditorAware<UUID> {
    private final CurrentUserProvider currentUserProvider;

    @Override
    public Optional<UUID> getCurrentAuditor() {
        try {
            return Optional.of(currentUserProvider.getCurrentUser().getUserId());
        }catch (Exception ex) {
            return Optional.empty();
        }
    }
}
