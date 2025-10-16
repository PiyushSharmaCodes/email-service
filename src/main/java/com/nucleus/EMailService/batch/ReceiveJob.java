package com.nucleus.EMailService.batch;

import com.nucleus.EMailService.service.MailReceiverService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ReceiveJob {
    @Autowired
    private MailReceiverService mailReceiverService;

    @Scheduled(fixedRate = 60000) // every 1 min
    public void fetchEmails() {
        mailReceiverService.checkInbox();
    }
}
