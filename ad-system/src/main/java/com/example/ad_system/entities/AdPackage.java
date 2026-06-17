package com.example.ad_system.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "ad_packages")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdPackage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // מספר זיהוי ייחודי של החבילה (מפתח ראשי רץ)

    private int maxDays; // מספר הימים שהפרסומת תופיע באתר

    private int maxClicks; // מספר הכניסות המקסימלי המותר לחבילה
}