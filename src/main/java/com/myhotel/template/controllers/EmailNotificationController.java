package com.myhotel.template.controllers;

import com.myhotel.template.models.MessageResult;
import com.myhotel.template.services.SurveyNotificationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/notifications")
public class EmailNotificationController {
    private final SurveyNotificationService notificationService;

    public EmailNotificationController(SurveyNotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/send/{surveyResponseId}")
    public ResponseEntity<MessageResult> sendNotification(@PathVariable Long surveyResponseId) {
        return ResponseEntity.ok(notificationService.notifyGuest(surveyResponseId));
    }

    @GetMapping("/")
    public ResponseEntity<List<MessageResult>> getSentEmails() {
        return ResponseEntity.ok(notificationService.getSentEmails());
    }
}
