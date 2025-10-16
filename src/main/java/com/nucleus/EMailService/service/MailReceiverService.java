package com.nucleus.EMailService.service;

import com.nucleus.EMailService.config.MailProperties;
import jakarta.mail.*;
import jakarta.mail.internet.MimeMessage;
import org.jsoup.Jsoup;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Properties;

@Service
public class MailReceiverService {

    private final MailProperties mailProperties;

    public MailReceiverService(MailProperties mailProperties) {
        this.mailProperties = mailProperties;
    }

    public void checkInbox() {
        try {
            // IMAP properties
            String host = mailProperties.getImap().getHost();
            int port = mailProperties.getImap().getPort();
            boolean sslEnable = mailProperties.getImap().isSslEnable();
            String protocol = "imap";

            Properties props = new Properties();
            props.put("mail.store.protocol", protocol);
            props.put("mail.imap.host", host);
            props.put("mail.imap.port", port);
            props.put("mail.imap.ssl.enable", sslEnable);

            // Create session with debug
            Session session = Session.getInstance(props);
            session.setDebug(true);

            // Connect to IMAP store
            Store store = session.getStore(protocol);
            store.connect(host, mailProperties.getUsername(), mailProperties.getPassword());

            // Open INBOX
            Folder inbox = store.getFolder("INBOX");
            inbox.open(Folder.READ_ONLY);

            int totalMessages = inbox.getMessageCount();
            int start = Math.max(1, totalMessages - 1); // last 2 messages
            int end = totalMessages;

            Message[] messages = inbox.getMessages(start, end);
            System.out.println("Fetching " + messages.length + " latest messages...");

            // Ensure downloads directory exists
            File downloadDir = new File("downloads");
            if (!downloadDir.exists()) downloadDir.mkdirs();

            for (Message message : messages) {
                System.out.println("--------------------------------------------------");
                System.out.println("From: " + message.getFrom()[0]);
                System.out.println("Subject: " + message.getSubject());
                System.out.println("Sent Date: " + message.getSentDate());

                String content = getTextFromMessage(message);
                System.out.println("Content: \n" + content);

                // Save attachments
                if (message.getContent() instanceof Multipart) {
                    Multipart multipart = (Multipart) message.getContent();
                    for (int i = 0; i < multipart.getCount(); i++) {
                        BodyPart part = multipart.getBodyPart(i);
                        if (Part.ATTACHMENT.equalsIgnoreCase(part.getDisposition())) {
                            String fileName = part.getFileName();
                            File file = new File(downloadDir, fileName);
                            try (FileOutputStream fos = new FileOutputStream(file)) {
                                part.writeTo(fos);
                            }
                            System.out.println("Attachment saved: " + file.getAbsolutePath());
                        }
                    }
                }

                System.out.println("--------------------------------------------------\n");
            }

            inbox.close(false);
            store.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Recursively extract text from message
    private String getTextFromMessage(Message message) throws Exception {
        if (message.isMimeType("text/plain")) {
            return message.getContent().toString();
        } else if (message.isMimeType("text/html")) {
            String html = (String) message.getContent();
            return Jsoup.parse(html).text(); // convert HTML to plain text
        } else if (message.isMimeType("multipart/*")) {
            Multipart multipart = (Multipart) message.getContent();
            for (int i = 0; i < multipart.getCount(); i++) {
                BodyPart part = multipart.getBodyPart(i);
                String result = getTextFromPart(part);
                if (!result.isEmpty()) return result;
            }
        }
        return "";
    }

    private String getTextFromPart(BodyPart part) throws Exception {
        if (part.isMimeType("text/plain")) {
            return (String) part.getContent();
        } else if (part.isMimeType("text/html")) {
            String html = (String) part.getContent();
            return Jsoup.parse(html).text();
        } else if (part.getContent() instanceof Multipart) {
            Multipart multipart = (Multipart) part.getContent();
            for (int i = 0; i < multipart.getCount(); i++) {
                String result = getTextFromPart(multipart.getBodyPart(i));
                if (!result.isEmpty()) return result;
            }
        }
        return "";
    }
}
