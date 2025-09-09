package com.myhotel.template.runners;

import com.myhotel.template.services.SurveyNotificationService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class NotificationRunner implements CommandLineRunner {

    private final SurveyNotificationService surveyNotificationService;

    public NotificationRunner(SurveyNotificationService surveyNotificationService) {
        this.surveyNotificationService = surveyNotificationService;
    }

    @Override
    public void run(String... args) {
        Long[] surveyResponseIds = {5L, 13L, 69L, 203L, 205L};

        for (Long id : surveyResponseIds) {
            surveyNotificationService.notifyGuest(id);
        }
    }
}

