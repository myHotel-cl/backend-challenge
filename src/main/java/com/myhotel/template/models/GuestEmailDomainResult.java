package com.myhotel.template.models;

public record GuestEmailDomainResult(String domain, Long count) {
    public GuestEmailDomainResult {
        if (domain == null || domain.isBlank()) {
            throw new IllegalArgumentException("Domain must not be null or blank");
        }
        if (count == null || count < 0) {
            throw new IllegalArgumentException("Count must not be null or negative");
        }
    }
}
