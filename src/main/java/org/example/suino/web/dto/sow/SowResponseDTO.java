package org.example.suino.web.dto.sow;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SowResponseDTO {
    private Long id;

    private String earTag;

    private Integer titsNumber;

    private LocalDate arrivalDate;

    private Boolean isActive;
}
