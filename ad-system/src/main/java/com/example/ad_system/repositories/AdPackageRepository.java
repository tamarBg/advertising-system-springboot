package com.example.ad_system.repositories;

import com.example.ad_system.entities.AdPackage;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdPackageRepository extends CrudRepository<AdPackage, Long> {
    // Long מייצג את סוג המפתח הראשי של החבילה (id)
}