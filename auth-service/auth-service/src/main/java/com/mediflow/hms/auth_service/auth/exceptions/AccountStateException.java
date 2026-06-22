package com.mediflow.hms.auth_service.auth.exceptions;

import com.mediflow.hms.auth_service.auth.entity.AccountStatus;
import lombok.Getter;

@Getter
public class AccountStateException extends RuntimeException {
    private final AccountStatus status;
    public AccountStateException(AccountStatus status) {
        this.status = status;
    }
}
