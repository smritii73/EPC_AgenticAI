package com.epc.models;

import lombok.Data;
import lombok.AllArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Data
@AllArgsConstructor
@Document(collection = "equipment_specs")
public class EquipmentSpec {
    @Id
    private String id;
    private String equipmentTag;        // "UPS-001"
    private String category;            // "Power Systems"
    private String requiredCertification; // "IEC 62040-3:2011"
    private double requiredCapacity;    // 500 (kVA)
    private List<String> requiredFeatures;
    private String expectedLeadTime;    // "12 weeks"
    private boolean isCriticalPath;
    private long createdAt;
}