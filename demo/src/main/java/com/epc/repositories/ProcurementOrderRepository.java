package com.epc.repositories;
import com.epc.models.ProcurementOrder;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProcurementOrderRepository extends MongoRepository<ProcurementOrder, String> {
    ProcurementOrder findByEquipmentTag(String equipmentTag);
}