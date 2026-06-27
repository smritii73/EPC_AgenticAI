package com.epc.controllers;

import com.epc.agents.RFISearchAgent;
import com.epc.models.RFIRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/rfi")
@CrossOrigin(origins = "http://localhost:3000")
public class RFIController {

    @Autowired
    private RFISearchAgent rfiAgent;

    @GetMapping("/search")
    public List<RFIRecord> search(@RequestParam String query) {
        return rfiAgent.searchSimilarRFIs(query);
    }

    @GetMapping("/equipment/{tag}")
    public List<RFIRecord> getByEquipment(@PathVariable String tag) {
        return rfiAgent.getRFIsByEquipment(tag);
    }
}