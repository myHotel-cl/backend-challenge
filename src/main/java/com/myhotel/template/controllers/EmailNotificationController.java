package com.myhotel.template.controllers;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.myhotel.template.entities.SentEmail;
import com.myhotel.template.services.SurveyNotificationService;

@RestController
@RequestMapping("/api/v1/notifications")
public class EmailNotificationController {
    private final SurveyNotificationService notificationService;

    public EmailNotificationController(SurveyNotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/send/{surveyResponseId}")
    public ResponseEntity<?> sendNotification(@PathVariable Long surveyResponseId) {
        return ResponseEntity.ok(notificationService.notifyGuest(surveyResponseId));
    }

    @GetMapping("/history")
    public ResponseEntity<List<SentEmail>> getEmailHistory(
            @RequestParam(required = false) List<Long> surveyIds) {

        List<SentEmail> emails = notificationService.getEmailHistory(surveyIds);
        return ResponseEntity.ok(emails);
    }

}
