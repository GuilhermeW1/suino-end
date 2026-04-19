package org.example.suino.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Transient;
import lombok.*;

import java.util.Map;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Vaccine extends SowEvent {
    private String vaccineName;

    @Transient
    @Override
    public Map<String, Object> getDetails() {
        return Map.of(
                "vaccineName", vaccineName
        );
    }

    @Override
    public String getType() {
        return "Vaccine";
    }
}
