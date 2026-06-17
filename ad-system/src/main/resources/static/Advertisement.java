package com.example.ad_system.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "advertisements")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Advertisement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // מספור אוטומטי (מפתח)

    private LocalDate creationDate; // תאריך יצירה (שדה אוטומטי)

    private String customerEmail; // כתובת מייל של הלקוח

    private Long packageId; // מספר/סוג חבילת הפרסום

    private int clicksCount = 0; // מספר הכניסות עד עתה (מאותחל באפס)

    private int zoneNumber; // מספר אזור באתר (1-4)

    private String imageName; // שם קובץ התמונה שהועתק לתיקיית האתר

    private boolean active = true; // מצב פרסום (מאותחל כפעיל - true)

    // פונקציה שרצה אוטומטית רגע לפני שהפרסומת נשמרת במסד הנתונים
    @PrePersist
    protected void onCreate() {
        this.creationDate = LocalDate.now(); // מגדיר אוטומטית את התאריך של היום
    }
}