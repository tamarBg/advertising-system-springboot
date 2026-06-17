package com.example.ad_system.controllers;

import com.example.ad_system.entities.Customer;
import com.example.ad_system.entities.Advertisement;
import com.example.ad_system.services.CustomerService;
import com.example.ad_system.services.AdService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // מאפשר לצד הלקוח להתחבר לשרת ללא חסימות דפדפן (CORS)
public class AdController {

    @Autowired
    private CustomerService customerService;

    @Autowired
    private AdService adService;

    // 1. בדיקה האם לקוח קיים לפי אימייל
    @GetMapping("/customers/check/{email}")
    public boolean checkCustomerExists(@PathVariable String email) {
        return customerService.isCustomerExists(email);
    }

    // 2. רישום לקוח חדש
    @PostMapping("/customers/register")
    public Customer registerCustomer(@RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }

    // 3. שמירת פרסומת חדשה במערכת
    @PostMapping("/advertisements")
    public Advertisement createAdvertisement(@RequestBody Advertisement advertisement) {
        return adService.saveAdvertisement(advertisement);
    }

    // 4. בדיקה והחזרת שם התמונה עבור אזור מסוים (1-4)
    @GetMapping("/zones/{zoneNumber}")
    public String getAdForZone(@PathVariable int zoneNumber) {
        return adService.getAdImageForZone(zoneNumber);
    }
}