package com.nucleus.EMailService.batch;

import com.nucleus.EMailService.model.MailRequest;
import com.nucleus.EMailService.service.MailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import jakarta.mail.MessagingException;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

//@Component
public class SendMailJob {

    @Autowired
    private MailService mailService;

    @Scheduled(fixedRate = 60000) // Run every 1 minute for POC
    public void runBatch() {
        System.out.println("🚀 Batch processing started...");
        try {
            Thread.sleep(3000); // simulate processing
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("✅ Batch processing finished.");

        // Prepare dynamic variables for template
        Map<String, Object> variables = new HashMap<>();
        variables.put("batchName", "Sales Data Load");
        variables.put("status", "SUCCESS");
        variables.put("recordsProcessed", 2345);
        variables.put("timestamp", java.time.LocalDateTime.now().toString());

        // Choose template dynamically (e.g., based on status)
        String template = "success-template";

        MailRequest request = new MailRequest(
                "piyushcodes123@gmail.com",
                "Batch Completed: Sales Data Load",
                template,
                variables
        );

        try {
            // If you want to attach a file
            ClassPathResource resource = new ClassPathResource("reports/sales-report.csv");
            File attachment = resource.getFile(); // gets the File object
            mailService.sendEmail(request, attachment.exists() ? attachment : null);
        } catch (MessagingException e) {
            e.printStackTrace();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
