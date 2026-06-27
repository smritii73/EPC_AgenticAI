package com.epc.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "rfi_records")
public class RFIRecord {
    @Id
    private String id;
    private String question;
    private String answer;
    private String relatedEquipment;
    private String category;  // "Electrical", "Cooling", "Structure"
    private long resolvedDate;
    private String resolution;
}