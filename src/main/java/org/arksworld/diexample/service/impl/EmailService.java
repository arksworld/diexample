package org.arksworld.diexample.service.impl;

import org.arksworld.diexample.service.MessageService;
import org.springframework.stereotype.Service;

@Service("emailService")
public class EmailService implements MessageService {
    @Override
    public void sendMessage(String message) {
        System.out.println("Sending email to " + message);
    }

}
