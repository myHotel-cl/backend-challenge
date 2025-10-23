package com.myhotel.template.services;

import com.myhotel.template.projections.EmailTemplateDataProjection;
import com.myhotel.template.repositories.SurveyResultRepository;
import org.springframework.stereotype.Service;

@Service
public class EmailTemplateService {

    private final EmailSenderService emailSenderService;
    private final SurveyResultRepository surveyResultRepository;


    public EmailTemplateService(EmailSenderService emailSenderService, SurveyResultRepository surveyResultRepository) {
        this.emailSenderService = emailSenderService;
        this.surveyResultRepository =surveyResultRepository;
    }

    public EmailTemplateDataProjection getTemplateData(Long surveyResponseId) {
        return surveyResultRepository.findEmailTemplateDataBySurveyResultId(surveyResponseId);
    }

    public String getRecipe(Long surveyResponseId) {
        EmailTemplateDataProjection templateDataProjection =  this.getTemplateData(surveyResponseId);
        return templateDataProjection.getGuestEmail();
    }


    public String buildMailMessage(Long surveyResponseId) {
        EmailTemplateDataProjection templateDataProjection =  this.getTemplateData(surveyResponseId);
        return emailSenderService.buildMailMessage(templateDataProjection);
    }

    public String getSenderName(Long surveyResponseId) {
        EmailTemplateDataProjection templateData =  this.getTemplateData(surveyResponseId);
        return templateData.getHotelName();
    }
}
