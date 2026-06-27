package com.epc.repositories;

import com.epc.models.RFIRecord;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface RFIRepository extends MongoRepository<RFIRecord, String> {
    List<RFIRecord> findByRelatedEquipment(String equipmentTag);
}