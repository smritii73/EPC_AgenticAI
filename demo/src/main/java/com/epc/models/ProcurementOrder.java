package com.epc.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Data
@Document(collection = "procurement_orders")
public class ProcurementOrder {
    @Id
    private String id;
    private String equipmentTag;
    private String vendorName;
    private double orderedCapacity;
    private List<String> includedFeatures;
    private String certification;
    private String estimatedDelivery;
    private String status;  // "ORDERED", "IN_TRANSIT", "DELIVERED"
    private List<ComplianceDeviation> deviations;
    private long createdAt;
}