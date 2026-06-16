package com.pragma.notifications.service;

import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    public void sendNotification(String message) {
        // Lógica para enviar notificación push
        System.out.println("Sending notification: " + message);
    }
}