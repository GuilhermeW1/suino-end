package org.example.suino.web.dto.sow;

import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SowCreateDTO {

    private String earTag;

    private Integer titsNumber;

    private LocalDate arrivalDate;

}
