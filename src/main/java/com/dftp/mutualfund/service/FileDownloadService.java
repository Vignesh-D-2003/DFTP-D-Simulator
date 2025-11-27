package com.dftp.mutualfund.service;

import com.jcraft.jsch.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.FileOutputStream;
import java.io.InputStream;

@Service
public class FileDownloadService {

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

    public void downloadCsvFile() throws Exception {
        System.out.println("Connecting to SFTP server to download file: " + host + ":" + port);
        
        JSch jsch = new JSch();
        Session session = jsch.getSession(username, host, port);
        session.setPassword(password);
        session.setConfig("StrictHostKeyChecking", "no");
        session.setTimeout(30000);
        
        session.connect();
        
        ChannelSftp sftpChannel = (ChannelSftp) session.openChannel("sftp");
        sftpChannel.connect();
        
        String remoteFile = remotePath + "orders.csv";
        String localFile = "downloaded_orders.csv";
        
        try (InputStream inputStream = sftpChannel.get(remoteFile);
             FileOutputStream outputStream = new FileOutputStream(localFile)) {
            
            byte[] buffer = new byte[1024];
            int bytesRead;
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
        }
        
        sftpChannel.disconnect();
        session.disconnect();
        
        System.out.println("CSV file downloaded successfully to: " + localFile);
    }
}