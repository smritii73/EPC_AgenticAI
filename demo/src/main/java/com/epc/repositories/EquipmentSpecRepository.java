package com.epc.repositories;
import com.epc.models.EquipmentSpec;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface EquipmentSpecRepository extends MongoRepository<EquipmentSpec, String> {
    EquipmentSpec findByEquipmentTag(String equipmentTag);
}