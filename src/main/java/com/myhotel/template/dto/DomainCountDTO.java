package com.myhotel.template.dto;

public class DomainCountDTO {
    public String domain;
    public Long count;

    public DomainCountDTO(String domain, Long count) {
        this.domain = domain;
        this.count = count;
    }

    public String getDomain() {
        return domain;
    }

    public void setDomain(String domain) {
        this.domain = domain;
    }

    public Long getCount() {
        return count;
    }

    public void setCount(Long count) {
        this.count = count;
    }
}
