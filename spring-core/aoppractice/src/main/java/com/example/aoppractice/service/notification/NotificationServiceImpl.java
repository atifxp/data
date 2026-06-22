package com.example.aoppractice.service.notification;

import org.springframework.stereotype.Service;

@Service
public class NotificationServiceImpl implements NotificationService {

    @Override
    public void sendEmail() {
        System.out.println("NotificationService: Sending Email");
    }

    @Override
    public void sendSMS() {
        System.out.println("NotificationService: Sending SMS");
    }
}