package com.myhotel.template.services;

import com.myhotel.template.exceptions.GuestServiceException;
import com.myhotel.template.models.GuestEmailDomainResult;
import com.myhotel.template.projections.GuestEmailDomainGroupProjection;
import com.myhotel.template.repositories.GuestRepository;
import org.springframework.stereotype.Service;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@Service
public class GuestService {

    private static final Logger log = LoggerFactory.getLogger(GuestService.class);

    private final GuestRepository repository;

    public GuestService(GuestRepository repository){
        this.repository = repository;
    }

    public List<GuestEmailDomainResult> getGuestEmailDomain() {
        try {
            List<GuestEmailDomainGroupProjection> groupedDomains = repository.findGroupedGuestEmailDomain();

            if (groupedDomains == null || groupedDomains.isEmpty()) {
                return List.of();
            }

            return groupedDomains.stream()
                    .map(groupedDomain -> new GuestEmailDomainResult(groupedDomain.getDomain(), groupedDomain.getCount()))
                    .toList();
        } catch (Exception e) {
            log.error("Failed to fetch guest email domains", e);
            throw new GuestServiceException("Error fetching guest email domains", e);
        }

    }

}
