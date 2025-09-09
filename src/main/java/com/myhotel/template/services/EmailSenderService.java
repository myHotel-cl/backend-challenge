package com.myhotel.template.services;

import com.myhotel.template.config.EmailSenderProperties;
import com.myhotel.template.entities.Email;
import com.myhotel.template.exceptions.EmailSendingException;
import com.myhotel.template.exceptions.EmailValidatingException;
import com.myhotel.template.models.MessageResult;
import com.myhotel.template.repositories.EmailRepository;
import org.springframework.stereotype.Service;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmailSenderService {

    private static final Logger log = LoggerFactory.getLogger(EmailSenderService.class);

    private final EmailSenderProperties properties;
    private final EmailRepository emailRepository;

    public EmailSenderService(EmailSenderProperties properties, EmailRepository emailRepository) {
        this.properties = properties;
        this.emailRepository = emailRepository;
    }

    public MessageResult sendEmail(String from, String to, String subject, String body) {
        if (from == null || from.isBlank() || to == null || to.isBlank()) {
            throw new EmailValidatingException("Sender and recipient must not be empty");
        }
        log.info("Email preview: {}", body);

        int timeout = properties.getTimeoutSeconds();
        log.info("[EMAIL] Sending with timeout of {} seconds", timeout);

        try {
            Thread.sleep(timeout * 1000L);
        } catch (InterruptedException e) {
            log.error("Email sending interrupted", e);
            Thread.currentThread().interrupt();
            throw new EmailSendingException("Email sending interrupted", e);
        }

        MessageResult result = new MessageResult(from,subject,to,body);

        Email email = new Email(from, to, subject, body);
        emailRepository.save(email);

        return result;
    }

    public List<MessageResult> getSentEmails() {
        try {
            return emailRepository.findAll()
                    .stream()
                    .map(e -> new MessageResult(e.getSender(), e.getSubject(), e.getRecipient(), e.getBody()))
                    .collect(Collectors.toList());
        } catch (Exception e) {
        log.error("Error fetching sent emails", e);
        return Collections.emptyList();
        }
    }
}
