package com.dftp.mutualfund.service;

import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;

@Service
public class ConnectionTest {
    private final JmsTemplate jmsTemplate;

    public ConnectionTest(JmsTemplate jmsTemplate) {
        this.jmsTemplate = jmsTemplate;
    }

    public boolean testConnection() {
        try {
            jmsTemplate.convertAndSend("test.queue", "ping");
            System.out.println("Connection: OK");
            return true;
        } catch (Exception e) {
            System.out.println("Connection: FAILED - " + e.getMessage());
            return false;
        }
    }
}