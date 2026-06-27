package com.epc.controllers;

import com.epc.agents.ComplianceCheckerAgent;
import com.epc.models.ComplianceDeviation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/compliance")
@CrossOrigin(origins = "http://localhost:3000")
public class ComplianceController {

    @Autowired
    private ComplianceCheckerAgent complianceAgent;

    @GetMapping("/check")
    public ComplianceResponse checkAllCompliance() {
        List<ComplianceDeviation> deviations = complianceAgent.checkCompliance();
        
        long criticalCount = deviations.stream()
            .filter(d -> d.getSeverity().equals("CRITICAL")).count();
        
        return new ComplianceResponse(
            "COMPLIANCE_CHECK_COMPLETE",
            deviations.size(),
            (int) criticalCount,
            deviations
        );
    }

    @GetMapping("/stats")
    public Map<String, Object> getComplianceStats() {
        List<ComplianceDeviation> deviations = complianceAgent.checkCompliance();
        
        Map<String, Object> stats = new HashMap<>();
        stats.put("total_deviations", deviations.size());
        stats.put("critical", deviations.stream().filter(d -> d.getSeverity().equals("CRITICAL")).count());
        stats.put("high", deviations.stream().filter(d -> d.getSeverity().equals("HIGH")).count());
        stats.put("medium", deviations.stream().filter(d -> d.getSeverity().equals("MEDIUM")).count());
        stats.put("top_issues", deviations.stream()
            .limit(3)
            .map(ComplianceDeviation::getType)
            .toList());
        
        return stats;
    }

    public static class ComplianceResponse {
        public String status;
        public int total_deviations;
        public int critical_count;
        public List<ComplianceDeviation> deviations;
        
        public ComplianceResponse(String status, int total, int critical, List<ComplianceDeviation> devs) {
            this.status = status;
            this.total_deviations = total;
            this.critical_count = critical;
            this.deviations = devs;
        }
    }
}