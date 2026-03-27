package org.arksworld.diexample.service;

import org.arksworld.diexample.service.impl.EmailService;
import org.arksworld.diexample.service.impl.NotificationService;
import org.arksworld.diexample.service.impl.SmsService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;


@ExtendWith(MockitoExtension.class)
public class NotificationServiceTest {

    private NotificationService notificationService;


    @Spy
    private EmailService emailService;

    @Spy
    private SmsService smsService;

    @BeforeEach
    void setUp(){
        notificationService = new NotificationService(emailService, smsService);
    }
    @Test
    public void testNotificationService() {
        notificationService.sendMessage("Hello World");
        verify(emailService, times(1)).sendMessage("Hello World");
        verify(smsService, times(1)).sendMessage("Hello World");
    }
}
