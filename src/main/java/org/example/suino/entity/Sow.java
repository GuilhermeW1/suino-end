package org.example.suino.entity;

import jakarta.persistence.*;
import jakarta.persistence.CascadeType;
import lombok.*;
import org.hibernate.annotations.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@SQLDelete(sql = "UPDATE sow SET is_deleted = true WHERE id = ?")
@SQLRestriction("deleted = false")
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

    @OneToMany(mappedBy = "sow", cascade =  CascadeType.ALL, orphanRemoval = true)
    private List<SowEvent> sowEvents;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @Column(columnDefinition = "boolean default false")
    private boolean deleted;
}
