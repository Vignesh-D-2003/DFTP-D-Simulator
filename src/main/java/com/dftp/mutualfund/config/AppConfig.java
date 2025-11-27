package com.dftp.mutualfund.config;

import com.dftp.mutualfund.mq.ActiveMqPublisher;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "simulator")
public class AppConfig {
    private Mq mq = new Mq();
    private Generator generator = new Generator();

    public Mq getMq() { return mq; }
    public void setMq(Mq mq) { this.mq = mq; }

    public Generator getGenerator() { return generator; }
    public void setGenerator(Generator generator) { this.generator = generator; }

    public static class Mq {
        private String host;
        private int port;
        private String username;
        private String password;
        private String queue;

        public String getHost() { return host; }
        public void setHost(String host) { this.host = host; }

        public int getPort() { return port; }
        public void setPort(int port) { this.port = port; }

        public String getUsername() { return username; }
        public void setUsername(String username) { this.username = username; }

        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }

        public String getQueue() { return queue; }
        public void setQueue(String queue) { this.queue = queue; }
    }

    public static class Generator {
        private String format;
        private int rows;
        private String date;
        private String currency;

        public String getFormat() { return format; }
        public void setFormat(String format) { this.format = format; }

        public int getRows() { return rows; }
        public void setRows(int rows) { this.rows = rows; }

        public String getDate() { return date; }
        public void setDate(String date) { this.date = date; }

        public String getCurrency() { return currency; }
        public void setCurrency(String currency) { this.currency = currency; }
    }

    @Bean
    public ActiveMqPublisher activeMqPublisher(@Value("${spring.activemq.broker-url}") String brokerUrl) throws Exception {
        ActiveMqPublisher publisher = new ActiveMqPublisher(brokerUrl, "orderdata.mq");
        publisher.connect();
        return publisher;
    }
}
