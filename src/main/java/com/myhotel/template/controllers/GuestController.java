package com.myhotel.template.controllers;

import com.myhotel.template.models.GuestEmailDomainResult;
import com.myhotel.template.services.GuestService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/guests")
public class GuestController {

    private final GuestService service;

    public GuestController(GuestService service) {
        this.service = service;
    }

    @GetMapping("/email-domains")
    public ResponseEntity<List<GuestEmailDomainResult>> getGuestEmailDomains() {
        return ResponseEntity.ok(service.getGuestEmailDomain());
    }
}