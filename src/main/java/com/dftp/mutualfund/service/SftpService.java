package com.dftp.mutualfund.service;

import com.jcraft.jsch.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.InputStream;

@Service
public class SftpService {

    @Value("${sftp.host:localhost}")
    private String host;

    @Value("${sftp.port:22}")
    private int port;

    @Value("${sftp.username:user}")
    private String username;

    @Value("${sftp.password:password}")
    private String password;

    @Value("${sftp.remote-path:/}")
    private String remotePath;

    public void uploadCsvFile() throws Exception {
        System.out.println("Connecting to SFTP server: " + host + ":" + port + " with user: " + username);
        
        JSch jsch = new JSch();
        Session session = jsch.getSession(username, host, port);
        session.setPassword(password);
        session.setConfig("StrictHostKeyChecking", "no");
        session.setTimeout(30000);
        
        session.connect();
        
        ChannelSftp sftpChannel = (ChannelSftp) session.openChannel("sftp");
        sftpChannel.connect();
        
        ClassPathResource resource = new ClassPathResource("orders.csv");
        try (InputStream inputStream = resource.getInputStream()) {
            sftpChannel.put(inputStream, remotePath + "orders.csv");
        }
        
        sftpChannel.disconnect();
        session.disconnect();
        
        System.out.println("CSV file uploaded successfully via SFTP");
    }
}