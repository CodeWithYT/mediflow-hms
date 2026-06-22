package com.mediflow.hms.patient_service.security;

import java.util.UUID;

public interface CurrentUserProvider {
    CurrentUser getCurrentUser();
}
