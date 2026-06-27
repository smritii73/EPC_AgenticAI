package com.epc.agents;

import com.epc.models.RFIRecord;
import com.epc.repositories.RFIRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class RFISearchAgent {

    @Autowired
    private RFIRepository rfiRepo;

    /**
     * Semantic search over RFI corpus
     * Returns relevant resolved RFIs
     */
    public List<RFIRecord> searchSimilarRFIs(String query) {
        List<RFIRecord> allRFIs = rfiRepo.findAll();
        
        // Simple keyword matching (in real app, use embeddings)
        return allRFIs.stream()
            .filter(rfi -> 
                rfi.getQuestion().toLowerCase().contains(query.toLowerCase()) ||
                rfi.getAnswer().toLowerCase().contains(query.toLowerCase()) ||
                rfi.getCategory().toLowerCase().contains(query.toLowerCase())
            )
            .sorted(Comparator.comparingLong(RFIRecord::getResolvedDate).reversed())
            .limit(5)
            .collect(Collectors.toList());
    }

    /**
     * Get RFIs by equipment tag
     */
    public List<RFIRecord> getRFIsByEquipment(String equipmentTag) {
        return rfiRepo.findByRelatedEquipment(equipmentTag);
    }
}