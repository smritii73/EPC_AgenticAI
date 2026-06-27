package com.epc.utils;

import com.epc.models.*;
import com.epc.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.*;

@Component
public class DataGenerator implements CommandLineRunner {

    @Autowired
    private EquipmentSpecRepository specRepo;
    
    @Autowired
    private ProcurementOrderRepository orderRepo;
    
    @Autowired
    private RFIRepository rfiRepo;

    @Override
    public void run(String... args) throws Exception {
        // Clear existing data
        specRepo.deleteAll();
        orderRepo.deleteAll();
        rfiRepo.deleteAll();

        // Generate equipment specs
        List<EquipmentSpec> specs = new ArrayList<>();
        specs.add(new EquipmentSpec("1", "UPS-001", "Power Systems", 
            "IEC 62040-3:2011", 500, 
            Arrays.asList("Hot-swap batteries", "Parallel capable"), 
            "16 weeks", true, System.currentTimeMillis()));
        
        specs.add(new EquipmentSpec("2", "CRAC-001", "Cooling", 
            "ASHRAE 90.1", 250, 
            Arrays.asList("Hot aisle containment", "Variable speed fans"), 
            "12 weeks", true, System.currentTimeMillis()));
        
        specs.add(new EquipmentSpec("3", "GEN-001", "Power Systems", 
            "ISO 8528-5:2018", 1000, 
            Arrays.asList("Automatic start", "Weather-proof enclosure"), 
            "20 weeks", true, System.currentTimeMillis()));
        
        specRepo.saveAll(specs);

        // Generate procurement orders (some compliant, some not)
        List<ProcurementOrder> orders = new ArrayList<>();
        
        // Order 1: COMPLIANT
        ProcurementOrder order1 = new ProcurementOrder();
        order1.setId("O1");
        order1.setEquipmentTag("UPS-001");
        order1.setVendorName("ABB Power Solutions");
        order1.setOrderedCapacity(500);
        order1.setIncludedFeatures(Arrays.asList("Hot-swap batteries", "Parallel capable"));
        order1.setCertification("IEC 62040-3:2011");
        order1.setEstimatedDelivery("16 weeks from 2026-06-27");
        order1.setStatus("ORDERED");
        order1.setDeviations(new ArrayList<>());
        order1.setCreatedAt(System.currentTimeMillis());
        
        // Order 2: NON-COMPLIANT (missing certification)
        ProcurementOrder order2 = new ProcurementOrder();
        order2.setId("O2");
        order2.setEquipmentTag("CRAC-001");
        order2.setVendorName("Schneider Electric");
        order2.setOrderedCapacity(250);
        order2.setIncludedFeatures(Arrays.asList("Hot aisle containment"));
        order2.setCertification("ASHRAE 90.0");  // WRONG - should be 90.1
        order2.setEstimatedDelivery("14 weeks from 2026-06-27");
        order2.setStatus("ORDERED");
        order2.setDeviations(new ArrayList<>());
        order2.setCreatedAt(System.currentTimeMillis());
        
        // Order 3: NON-COMPLIANT (capacity mismatch)
        ProcurementOrder order3 = new ProcurementOrder();
        order3.setId("O3");
        order3.setEquipmentTag("GEN-001");
        order3.setVendorName("Cummins Power");
        order3.setOrderedCapacity(800);  // WRONG - should be 1000
        order3.setIncludedFeatures(Arrays.asList("Automatic start"));
        order3.setCertification("ISO 8528-5:2018");
        order3.setEstimatedDelivery("22 weeks from 2026-06-27");
        order3.setStatus("IN_TRANSIT");
        order3.setDeviations(new ArrayList<>());
        order3.setCreatedAt(System.currentTimeMillis());
        
        orderRepo.saveAll(Arrays.asList(order1, order2, order3));

        // Generate RFI records
        List<RFIRecord> rfis = new ArrayList<>();
        rfis.add(createRFI("1", 
            "Can UPS-001 support N+1 redundancy configuration?",
            "Yes, ABB UPS systems support parallel operation for N+1 and N+X redundancy. See technical datasheet section 3.2.1",
            "UPS-001", "Power Systems", "Deploy in dual configuration"));
        
        rfis.add(createRFI("2",
            "What is the lead time for custom CRAC units with aisle containment?",
            "Standard CRAC with hot aisle containment is 12 weeks from order. Custom configurations add 4 weeks.",
            "CRAC-001", "Cooling", "Plan procurement with 16-week buffer"));
        
        rfis.add(createRFI("3",
            "Does the generator require weather protection in outdoor placement?",
            "Yes, all generators should be in NEMA 4X enclosures if outdoor. Adds 2 weeks to delivery.",
            "GEN-001", "Power Systems", "Specify weather-proof enclosure in PO"));
        
        rfiRepo.saveAll(rfis);

        System.out.println("✅ Sample data generated: " + specs.size() + " specs, " + 
                          orders.size() + " orders, " + rfis.size() + " RFIs");
    }

    private RFIRecord createRFI(String id, String q, String a, String equip, String cat, String res) {
        RFIRecord rfi = new RFIRecord();
        rfi.setId(id);
        rfi.setQuestion(q);
        rfi.setAnswer(a);
        rfi.setRelatedEquipment(equip);
        rfi.setCategory(cat);
        rfi.setResolvedDate(System.currentTimeMillis());
        rfi.setResolution(res);
        return rfi;
    }
}