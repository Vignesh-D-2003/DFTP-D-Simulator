package com.dftp.mutualfund.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class HttpDownloadService {

    @Value("${remote.system.url:http://localhost:8082/api/files/orders.csv}")
    private String remoteUrl;

    public void downloadCsvFromSystem() throws Exception {
        System.out.println("Downloading CSV from remote system: " + remoteUrl);
        
        URL url = new URL(remoteUrl);
        HttpURLConnection connection = (HttpURLConnection) url.openConnection();
        connection.setRequestMethod("GET");
        connection.setConnectTimeout(10000);
        connection.setReadTimeout(10000);
        
        int responseCode = connection.getResponseCode();
        if (responseCode != 200) {
            throw new Exception("Failed to download file. Response code: " + responseCode);
        }
        
        try (InputStream inputStream = connection.getInputStream();
             FileOutputStream outputStream = new FileOutputStream("remote_orders.csv")) {
            
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        }
        
        connection.disconnect();
        System.out.println("CSV file downloaded successfully from remote system to: remote_orders.csv");
    }
}