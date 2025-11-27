package com.dftp.mutualfund.mq;

import org.apache.activemq.ActiveMQConnectionFactory;
import org.apache.activemq.ActiveMQConnection;
import org.apache.activemq.ActiveMQSession;
import org.apache.activemq.command.ActiveMQQueue;
import org.apache.activemq.command.ActiveMQTextMessage;

import java.io.Serializable;
public class ActiveMqPublisher implements AutoCloseable {

    private final String brokerUrl;
    private final String queueName;

    private ActiveMQConnectionFactory connectionFactory;
    private ActiveMQConnection connection;
    private ActiveMQSession session;
    private org.apache.activemq.ActiveMQMessageProducer producer;

    public ActiveMqPublisher(String brokerUrl, String queueName) {
        this.brokerUrl = brokerUrl;
        this.queueName = queueName;
    }

 
    public void connect() throws Exception {
        connectionFactory = new ActiveMQConnectionFactory(brokerUrl);
        connection = (ActiveMQConnection) connectionFactory.createConnection();
        connection.start();
        
        session = (ActiveMQSession) connection.createSession(false, ActiveMQSession.AUTO_ACKNOWLEDGE);
        ActiveMQQueue destination = new ActiveMQQueue(queueName);
        producer = (org.apache.activemq.ActiveMQMessageProducer) session.createProducer(destination);
    }

   
    public void publish(String text) throws Exception {
        ensureConnected();
        ActiveMQTextMessage message = (ActiveMQTextMessage) session.createTextMessage(text);
        producer.send(message);
    }

    private void ensureConnected() throws Exception {
        if (connection == null || session == null || producer == null) {
            throw new IllegalStateException("Not connected to ActiveMQ. Call connect() first.");
        }
    }

   
    @Override
    public void close() throws Exception {
        try {
            if (producer != null) producer.close();
        } catch (Exception ignored) {}
        try {
            if (session != null) session.close();
        } catch (Exception ignored) {}
        try {
            if (connection != null) connection.close();
        } catch (Exception ignored) {}
    }
}
