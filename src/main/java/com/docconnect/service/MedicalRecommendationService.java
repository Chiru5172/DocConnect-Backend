package com.docconnect.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class MedicalRecommendationService {

    public String recommendSpecialist(String symptoms) {

        symptoms = symptoms.toLowerCase();

        Map<String, Integer> scores = new HashMap<>();

        scores.put("Cardiology", 0);
        scores.put("Neurology", 0);
        scores.put("Dermatology", 0);
        scores.put("Orthopedic", 0);
        scores.put("Gastroenterology", 0);
        scores.put("ENT", 0);
        scores.put("Ophthalmology", 0);

        // Cardiology
        if (symptoms.contains("chest")) scores.put("Cardiology", scores.get("Cardiology") + 1);
        if (symptoms.contains("heart")) scores.put("Cardiology", scores.get("Cardiology") + 1);
        if (symptoms.contains("breathing")) scores.put("Cardiology", scores.get("Cardiology") + 1);

        // Neurology
        if (symptoms.contains("headache")) scores.put("Neurology", scores.get("Neurology") + 1);
        if (symptoms.contains("migraine")) scores.put("Neurology", scores.get("Neurology") + 1);

        // Orthopedic
        if (symptoms.contains("joint")) scores.put("Orthopedic", scores.get("Orthopedic") + 1);
        if (symptoms.contains("bone")) scores.put("Orthopedic", scores.get("Orthopedic") + 1);

        // Dermatology
        if (symptoms.contains("skin")) scores.put("Dermatology", scores.get("Dermatology") + 1);
        if (symptoms.contains("rash")) scores.put("Dermatology", scores.get("Dermatology") + 1);

        // Gastroenterology
        if (symptoms.contains("stomach")) scores.put("Gastroenterology", scores.get("Gastroenterology") + 1);

        // ENT
        if (symptoms.contains("ear")) scores.put("ENT", scores.get("ENT") + 1);

        // Ophthalmology
        if (symptoms.contains("eye")) scores.put("Ophthalmology", scores.get("Ophthalmology") + 1);

        // 🔴 IMPORTANT FIX
        int maxScore = scores.values().stream().max(Integer::compareTo).orElse(0);

        // If no symptoms matched → General Physician
        if (maxScore == 0) {
            return "General Physician";
        }

        // Otherwise return highest scored specialization
        return scores.entrySet()
                .stream()
                .filter(entry -> entry.getValue() == maxScore)
                .findFirst()
                .get()
                .getKey();
    }
}
