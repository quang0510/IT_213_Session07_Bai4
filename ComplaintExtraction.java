package com.rikkei.crm.dto;

public record ComplaintExtraction(
    String orderCode, 
    String issueType, 
    int delayHours, 
    String customerDemand,
    boolean requiresUrgentEscalation
) {}
