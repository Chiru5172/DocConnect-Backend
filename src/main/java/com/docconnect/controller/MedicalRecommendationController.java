package com.docconnect.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.docconnect.service.MedicalRecommendationService;

@RestController
@RequestMapping("/recommend")
@CrossOrigin("*")
public class MedicalRecommendationController {

    @Autowired
    private MedicalRecommendationService service;

    @PostMapping
    public String recommend(@RequestBody String symptoms) {
        return service.recommendSpecialist(symptoms);
    }
}
