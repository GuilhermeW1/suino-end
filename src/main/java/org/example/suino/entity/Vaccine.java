package org.example.suino.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Transient;

import java.util.Map;

@Entity

public class Vaccine extends SowEvent {
    private String vaccineName;

    @Transient
    @Override
    public Map<String, Object> getDetails() {
        return Map.of(
                "vaccineName", vaccineName
        );
    }

}
