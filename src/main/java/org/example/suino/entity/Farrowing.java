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

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table
public class Farrowing {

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

    @OneToOne(optional = false)
    @JoinColumn(name = "cycle_id")
    private ReproductiveCycle cycle;

    @OneToOne(optional = false)
    @JoinColumn(name = "insemination_id")
    private Insemination insemination;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    private LocalDateTime deletedAt;

    @Column(nullable = false, columnDefinition = "boolean default true")
    private Boolean isActive;
}
