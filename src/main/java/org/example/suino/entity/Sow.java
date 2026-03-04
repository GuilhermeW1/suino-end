package org.example.suino.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.SoftDelete;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "sow")
public class Sow {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String earTag;

    @Column
    private Integer titsNumber;

    @Column
    private LocalDate arrivalDate;

    @Column(nullable = false, columnDefinition = "boolean default true")
    private Boolean isActive;
    
    @OneToMany(mappedBy = "sow")
    private List<ReproductiveCycle> cycles;

    @OneToMany(mappedBy = "sow")
    private List<SowEvent> sowEvents;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    private LocalDateTime deletedAt;
}
