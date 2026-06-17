package com.example.ad_system.services;

import com.example.ad_system.entities.AdPackage;
import com.example.ad_system.entities.Advertisement;
import com.example.ad_system.repositories.AdPackageRepository;
import com.example.ad_system.repositories.AdvertisementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Optional;

@Service
public class AdService {

    @Autowired
    private AdvertisementRepository adRepository;

    @Autowired
    private AdPackageRepository packageRepository;

    // שמירת פרסומת חדשה
    public Advertisement saveAdvertisement(Advertisement advertisement) {
        return adRepository.save(advertisement);
    }

    // האלגוריתם הראשי להצגת פרסומת באזור מסוים
    public String getAdImageForZone(int zoneNumber) {
        // 1. בדיקה האם יש פרסומת פעילה באזור זה
        Optional<Advertisement> activeAdOpt = adRepository.findByZoneNumberAndActive(zoneNumber, true);

        // 2. אם אין פרסומת פעילה, מחזירים מחרוזת ריקה
        if (activeAdOpt.isEmpty()) {
            return "";
        }

        Advertisement ad = activeAdOpt.get();

        // שליפת נתוני החבילה של הפרסומת כדי לדעת מה המקסימום המותר
        Optional<AdPackage> adPackageOpt = packageRepository.findById(ad.getPackageId());
        if (adPackageOpt.isEmpty()) {
            return ""; // הגנה למקרה שהחבילה לא קיימת
        }
        AdPackage adPackage = adPackageOpt.get();

        // חישוב כמה ימים עברו מאז יצירת הפרסומת ועד היום
        long daysPassed = ChronoUnit.DAYS.between(ad.getCreationDate(), LocalDate.now());

        // 3. בדיקה האם הפרסומת עדיין בתוקף
        boolean isClicksValid = ad.getClicksCount() < adPackage.getMaxClicks();
        boolean isDaysValid = daysPassed < adPackage.getMaxDays();

        if (isClicksValid && isDaysValid) {
            // הפרסומת בתוקף! נעדכן את מספר הכניסות באחד ונשמור
            ad.setClicksCount(ad.getClicksCount() + 1);
            adRepository.save(ad);
            return ad.getImageName(); // נחזיר את שם התמונה
        } else {
            // 4. הפרסומת כבר אינה בתוקף - משנים סטטוס ללא פעיל ומחזירים מחרוזת ריקה
            ad.setActive(false);
            adRepository.save(ad);
            return "";
        }
    }
}