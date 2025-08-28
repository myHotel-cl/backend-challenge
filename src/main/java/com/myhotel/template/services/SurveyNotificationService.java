package com.myhotel.template.services;

import com.myhotel.template.entities.SentEmail;
import com.myhotel.template.models.MessageResult;
import com.myhotel.template.repositories.SentEmailRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class SurveyNotificationService {

    private final EmailSenderService emailSenderService;
    private final EmailTemplateService emailTemplateService;
    private final SentEmailRepository sentEmailRepository;

    public SurveyNotificationService(EmailSenderService emailSenderService,
            EmailTemplateService emailTemplateService,
            SentEmailRepository sentEmailRepository) {
        this.emailSenderService = emailSenderService;
        this.emailTemplateService = emailTemplateService;
        this.sentEmailRepository = sentEmailRepository;
    }

    public MessageResult notifyGuest(Long surveyResponseId) {
        String from = emailTemplateService.getSenderName(surveyResponseId);
        String to = emailTemplateService.getRecipe(surveyResponseId);
        String subject = "Thank you for your feedback!";
        String body = emailTemplateService.buildMailMessage(surveyResponseId);

        MessageResult result = emailSenderService.sendEmail(from, to, subject, body);

        SentEmail sentEmail = new SentEmail();
        sentEmail.setSurveyId(surveyResponseId);
        sentEmail.setFrom(from);
        sentEmail.setTo(to);
        sentEmail.setSubject(subject);
        sentEmail.setMessage(body);
        sentEmail.setSentAt(LocalDateTime.now());
        sentEmailRepository.save(sentEmail);

        return result;
    }

    public List<SentEmail> getEmailHistory(List<Long> surveyIds) {
        if (surveyIds != null && !surveyIds.isEmpty()) {
            return sentEmailRepository.findAllBySurveyIdIn(surveyIds);
        } else {
            return sentEmailRepository.findAll();
        }
    }
}
