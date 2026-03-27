package org.arksworld.diexample.service.impl;

import org.arksworld.diexample.service.MessageService;
import org.springframework.stereotype.Service;

@Service("smsService")
public class SmsService implements MessageService {
    @Override
    public void sendMessage(String message) {
        System.out.println("SMS Service: " + message);
    }
}

