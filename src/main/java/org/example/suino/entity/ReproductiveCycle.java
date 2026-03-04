package org.example.suino.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "reproductive_cycle")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReproductiveCycle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime startDate;
    private LocalDateTime endDate;

    @ManyToOne(optional = false)
    @JoinColumn(name = "sow_id")
    private Sow sow;

    @OneToMany(mappedBy = "cycle")
    private List<Insemination> inseminations;

    @OneToOne(mappedBy = "cycle")
    private Farrowing farrowing;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Column(nullable = false, columnDefinition = "boolean default true")
    private Boolean isActive;
}
