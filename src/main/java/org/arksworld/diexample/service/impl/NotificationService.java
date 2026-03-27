package org.arksworld.diexample.service.impl;

import org.arksworld.diexample.service.MessageService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    @Qualifier("emailService")
    private MessageService emailService;

    @Qualifier("smsService")
    private MessageService smsService;

    public NotificationService(MessageService emailService, MessageService smsService) {
        this.emailService = emailService;
        this.smsService = smsService;
    }

    public void sendMessage(String message) {
        emailService.sendMessage(message);
        smsService.sendMessage(message);
    }
}
