package com.epc.agents;

import com.epc.models.*;
import com.epc.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class ComplianceCheckerAgent {

    @Autowired
    private EquipmentSpecRepository specRepo;
    
    @Autowired
    private ProcurementOrderRepository orderRepo;

    /**
     * Compare procurement orders against specifications
     * Returns list of deviations
     */
    public List<ComplianceDeviation> checkCompliance() {
        List<ComplianceDeviation> deviations = new ArrayList<>();
        
        List<EquipmentSpec> specs = specRepo.findAll();
        
        for (EquipmentSpec spec : specs) {
            ProcurementOrder order = orderRepo.findByEquipmentTag(spec.getEquipmentTag());
            
            if (order == null) {
                deviations.add(createDeviation(
                    "MISSING_ORDER",
                    "No procurement order found for " + spec.getEquipmentTag(),
                    "CRITICAL",
                    "Create purchase order immediately"
                ));
                continue;
            }
            
            // Check 1: Certification Match
            if (!order.getCertification().equals(spec.getRequiredCertification())) {
                deviations.add(createDeviation(
                    "CERTIFICATION_MISMATCH",
                    "Ordered: " + order.getCertification() + 
                    " | Required: " + spec.getRequiredCertification(),
                    "HIGH",
                    "Contact vendor to provide required certification"
                ));
            }
            
            // Check 2: Capacity
            if (order.getOrderedCapacity() < spec.getRequiredCapacity()) {
                deviations.add(createDeviation(
                    "CAPACITY_MISMATCH",
                    "Ordered capacity: " + order.getOrderedCapacity() + 
                    "kVA | Required: " + spec.getRequiredCapacity() + "kVA",
                    "CRITICAL",
                    "Reject order and reissue with correct capacity"
                ));
            }
            
            // Check 3: Features
            for (String feature : spec.getRequiredFeatures()) {
                if (!order.getIncludedFeatures().contains(feature)) {
                    deviations.add(createDeviation(
                        "MISSING_FEATURE",
                        "Required feature '" + feature + "' not in ordered equipment",
                        "MEDIUM",
                        "Request addendum from vendor"
                    ));
                }
            }
            
            // Check 4: Lead Time Risk
            if (spec.isCriticalPath() && isLeadTimeAtRisk(order.getEstimatedDelivery())) {
                deviations.add(createDeviation(
                    "LEAD_TIME_RISK",
                    "Critical path item '" + spec.getEquipmentTag() + 
                    "' delivery at risk (ETA: " + order.getEstimatedDelivery() + ")",
                    "HIGH",
                    "Expedite order or identify alternative supplier"
                ));
            }
        }
        
        return deviations;
    }
    
    private ComplianceDeviation createDeviation(String type, String desc, String severity, String rec) {
        ComplianceDeviation dev = new ComplianceDeviation();
        dev.setType(type);
        dev.setDescription(desc);
        dev.setSeverity(severity);
        dev.setRecommendation(rec);
        return dev;
    }
    
    private boolean isLeadTimeAtRisk(String deliveryDate) {
        // Simple heuristic: if delivery > 14 weeks from now, flag as risk
        return deliveryDate.contains("20") && Integer.parseInt(deliveryDate.split("week")[0]) > 14;
    }
}