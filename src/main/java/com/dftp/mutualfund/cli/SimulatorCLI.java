package com.dftp.mutualfund.cli;

import com.dftp.mutualfund.service.DistributorSimulator;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class SimulatorCLI implements ApplicationRunner {

    private final DistributorSimulator distributorSimulator;

    public SimulatorCLI(DistributorSimulator distributorSimulator) {
        this.distributorSimulator = distributorSimulator;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        System.out.println("=== Mutual Fund Order Simulator ===");
        System.out.println("Starting automatic order processing...");
        
        distributorSimulator.sendAllOrders();
        
        System.out.println("All orders from CSV have been sent to MQ.");
        System.out.println("Application completed successfully.");
    }
}