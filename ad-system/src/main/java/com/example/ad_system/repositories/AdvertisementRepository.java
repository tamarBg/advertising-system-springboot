package com.example.ad_system.repositories;

import com.example.ad_system.entities.Advertisement;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface AdvertisementRepository extends CrudRepository<Advertisement, Long> {

    // פונקציה מותאמת אישית שמוצאת פרסומת לפי מספר אזור וסטטוס פעיל
    Optional<Advertisement> findByZoneNumberAndActive(int zoneNumber, boolean active);
}