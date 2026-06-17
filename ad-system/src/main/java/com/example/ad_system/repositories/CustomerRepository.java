package com.example.ad_system.repositories;

import com.example.ad_system.entities.Customer;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CustomerRepository extends CrudRepository<Customer, String> {
    // String מייצג את סוג המפתח הראשי של הלקוח (האימייל)
}