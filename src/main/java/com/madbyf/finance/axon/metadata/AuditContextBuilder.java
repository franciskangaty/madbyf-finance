package com.madbyf.finance.axon.metadata;

import com.madbyf.finance.shared.audit.AuditContext;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.core.Authentication;

/** Builds the immutable audit context for an HTTP request. */
public interface AuditContextBuilder {
    AuditContext build(HttpServletRequest request, Authentication authentication);
}
