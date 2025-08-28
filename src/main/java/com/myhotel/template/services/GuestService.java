package com.myhotel.template.services;

import com.myhotel.template.models.EmailDomainCount;
import com.myhotel.template.repositories.GuestRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GuestService {

    private final GuestRepository guestRepository;

    public GuestService(GuestRepository guestRepository) {
        this.guestRepository = guestRepository;
    }

    public List<EmailDomainCount> getGuestsByDomain() {
        return guestRepository.countGuestsByEmailDomain().stream()
                .map(row -> new EmailDomainCount(
                        (String) row[0],
                        ((Number) row[1]).longValue()))
                .collect(Collectors.toList());
    }
}
