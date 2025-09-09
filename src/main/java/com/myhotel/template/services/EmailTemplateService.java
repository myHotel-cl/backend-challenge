package com.myhotel.template.services;

import com.myhotel.template.exceptions.EmailValidatingException;
import com.myhotel.template.projections.EmailTemplateDataProjection;
import com.myhotel.template.repositories.SurveyResultRepository;
import org.springframework.stereotype.Service;

@Service
public class EmailTemplateService {

    private final SurveyResultRepository surveyResultRepository;


    public EmailTemplateService(SurveyResultRepository surveyResultRepository) {
        this.surveyResultRepository = surveyResultRepository;
    }

    public EmailTemplateDataProjection getTemplateData(Long surveyResponseId) {
        EmailTemplateDataProjection templateData = surveyResultRepository.findEmailTemplateDataBySurveyResultId(surveyResponseId);

        if (templateData == null) {
            throw new EmailValidatingException("No template data found for surveyResponseId " + surveyResponseId);
        }

        return templateData;
    }

    public String getRecipe(Long surveyResponseId) {
        EmailTemplateDataProjection templateDataProjection =  this.getTemplateData(surveyResponseId);
        return templateDataProjection.getGuestEmail();
    }


    public String buildMailMessage(Long surveyResponseId) {
        EmailTemplateDataProjection templateDataProjection =  this.getTemplateData(surveyResponseId);
        return String.format("Thanks %s for answering our survey. Kind regards, %s!",
                templateDataProjection.getGuestName(),
                templateDataProjection.getHotelName());
    }

    public String getSenderName(Long surveyResponseId) {
        EmailTemplateDataProjection templateData =  this.getTemplateData(surveyResponseId);
        return templateData.getHotelName();
    }
}
