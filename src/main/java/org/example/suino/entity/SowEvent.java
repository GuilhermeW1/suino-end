package org.example.suino.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.suino.web.dto.event.SowEventDto;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;

@Table
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class SowEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String description;

    private LocalDate eventDate;

    public SowEventDto toView() {
        return new SowEventDto(
                getId(),
                getDescription(),
                getCreatedAt(),
                getDetails()
        );
    }

    public abstract Map<String, Object> getDetails();

    @ManyToOne(optional = false)
    @JoinColumn(name = "sow_id", nullable = false)
    private Sow sow;

    @CreationTimestamp
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt;




}
