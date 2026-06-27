package com.epc.models;

import lombok.Data;

@Data
public class ComplianceDeviation {
    private String type;        // "MISSING_CERTIFICATION", "CAPACITY_MISMATCH", "LEAD_TIME_RISK"
    private String description;
    private String severity;    // "CRITICAL", "HIGH", "MEDIUM"
    private String recommendation;
}