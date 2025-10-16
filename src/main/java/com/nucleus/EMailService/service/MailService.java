package com.nucleus.EMailService.service;

import com.nucleus.EMailService.model.MailRequest;
import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.FileSystemResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

import java.io.File;

@Service
public class MailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    private TemplateEngine templateEngine;

    public void sendEmail(MailRequest mailRequest, File attachment) throws MessagingException {
        // Prepare context for template
        Context context = new Context();
        context.setVariables(mailRequest.getVariables());

        String htmlContent = templateEngine.process(mailRequest.getTemplateName(), context);

        MimeMessage message = mailSender.createMimeMessage();
        MimeMessageHelper helper = new MimeMessageHelper(message, attachment != null);

        helper.setTo(mailRequest.getTo());
        helper.setSubject(mailRequest.getSubject());
        helper.setText(htmlContent, true);
        helper.setFrom("piyushsharmapm@gmail.com");

        if (attachment != null) {
            FileSystemResource file = new FileSystemResource(attachment);
            helper.addAttachment(attachment.getName(), file);
        }

        mailSender.send(message);
        System.out.println("✅ Mail sent successfully to " + mailRequest.getTo());
    }
}
