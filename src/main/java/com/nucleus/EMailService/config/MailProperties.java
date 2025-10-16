package com.nucleus.EMailService.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Configuration
@ConfigurationProperties(prefix = "spring.mail")
public class MailProperties {

    // SMTP fields
    private String host;
    private int port;
    private String username;
    private String password;
    private boolean sslEnable;

    // Nested IMAP class
    private Imap imap;

    public static class Imap {
        private String host;
        private int port;
        private boolean sslEnable;

        // getters & setters
        public String getHost() { return host; }
        public void setHost(String host) { this.host = host; }

        public int getPort() { return port; }
        public void setPort(int port) { this.port = port; }

        public boolean isSslEnable() { return sslEnable; }
        public void setSslEnable(boolean sslEnable) { this.sslEnable = sslEnable; }
    }

    // getters & setters
    public String getHost() { return host; }
    public void setHost(String host) { this.host = host; }

    public int getPort() { return port; }
    public void setPort(int port) { this.port = port; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public boolean isSslEnable() { return sslEnable; }
    public void setSslEnable(boolean sslEnable) { this.sslEnable = sslEnable; }

    public Imap getImap() { return imap; }
    public void setImap(Imap imap) { this.imap = imap; }
}
