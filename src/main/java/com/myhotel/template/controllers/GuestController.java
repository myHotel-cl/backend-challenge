package com.myhotel.template.controllers;

import com.myhotel.template.models.EmailDomainCount;
import com.myhotel.template.services.GuestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/guests")
public class GuestController {

    private final GuestService guestService;

    public GuestController(GuestService guestService) {
        this.guestService = guestService;
    }

    @GetMapping("/domains")
    public ResponseEntity<List<EmailDomainCount>> getGuestsByDomain() {
        List<EmailDomainCount> domains = guestService.getGuestsByDomain();
        return ResponseEntity.ok(domains);
    }
}
