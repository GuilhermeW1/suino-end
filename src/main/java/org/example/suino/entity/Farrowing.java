package org.example.suino.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table
public class Farrowing extends SowEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Integer bornAlive;

    @Column
    private Integer bornDeath;

    @Column
    private LocalDate bornDate;

    @Column
    private Integer totalBorn;

    @Override
    public Map<String, Object> getDetails() {
        return Map.of(
                "bornAlive", getBornAlive(),
                "bornDeath", getBornDate(),
                "bornDate", getBornDate(),
                "totalBorn", getTotalBorn()
        );
    }

    @Override
    public String getType() {
        return "";
    }
}
