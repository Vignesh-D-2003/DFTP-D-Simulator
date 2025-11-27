package com.dftp.mutualfund.service;

import com.dftp.mutualfund.mq.ActiveMqPublisher;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

@Service
public class DistributorSimulator {

    private final ActiveMqPublisher mqPublisher;
    private int currentIndex = 0;
    private final List<String> dataRecords;

    public DistributorSimulator(ActiveMqPublisher mqPublisher) throws Exception {
        this.mqPublisher = mqPublisher;
        this.dataRecords = loadOrdersFromCsv();
    }

    private List<String> loadOrdersFromCsv() throws Exception {
        List<String> orders = new ArrayList<>();
        ClassPathResource resource = new ClassPathResource("orders.csv");
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(resource.getInputStream()))) {
            String line;
            while ((line = reader.readLine()) != null) {
                orders.add(line.trim());
            }
        }
        return orders;
    }



    public void sendOrder() throws Exception {
        mqPublisher.publish(dataRecords.get(currentIndex % dataRecords.size()));
        currentIndex++;
    }

    public void sendOrders(int count) throws Exception {
        for (int i = 0; i < count; i++) {
            sendOrder();
        }
    }

    public int getUnsentOrdersCount() {
        return dataRecords.size() - (currentIndex % dataRecords.size());
    }

    public void sendAllOrders() throws Exception {
        System.out.println("Sending all " + dataRecords.size() + " orders from CSV to MQ...");
        for (String order : dataRecords) {
            mqPublisher.publish(order);
        }
        System.out.println("Successfully sent " + dataRecords.size() + " orders to MQ.");
    }
}