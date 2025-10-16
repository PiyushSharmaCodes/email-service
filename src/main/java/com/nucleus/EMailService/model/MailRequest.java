package com.nucleus.EMailService.model;

import java.util.Map;

public class MailRequest {
    private String to;
    private String subject;
    private String templateName;
    private Map<String, Object> variables;

    public MailRequest(String to, String subject, String templateName, Map<String, Object> variables) {
        this.to = to;
        this.subject = subject;
        this.templateName = templateName;
        this.variables = variables;
    }

    public String getTo() { return to; }
    public String getSubject() { return subject; }
    public String getTemplateName() { return templateName; }
    public Map<String, Object> getVariables() { return variables; }
}
