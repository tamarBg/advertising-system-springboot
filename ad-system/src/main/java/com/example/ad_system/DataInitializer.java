package com.example.ad_system;

import com.example.ad_system.entities.AdPackage;
import com.example.ad_system.repositories.AdPackageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private AdPackageRepository packageRepository;

    @Override
    public void run(String... args) throws Exception {
        // נבדוק אם מסד הנתונים ריק מחבילות, ואם כן - נכניס חבילות דיפולטיביות
        if (packageRepository.count() == 0) {

            // חבילה 1: מסלול בסיסי - 7 ימים או 100 כניסות (קליקים)
            packageRepository.save(new AdPackage(null, 7, 100));

            // חבילה 2: מסלול עסקי - 30 יום או 500 כניסות (קליקים)
            packageRepository.save(new AdPackage(null, 30, 500));

            // חבילה 3: מסלול פרימיום - 90 יום או 2000 כניסות (קליקים)
            packageRepository.save(new AdPackage(null, 90, 2000));

            System.out.println(">> חבילות הפרסום הראשוניות הוכנסו בהצלחה למסד הנתונים!");
        }
    }
}