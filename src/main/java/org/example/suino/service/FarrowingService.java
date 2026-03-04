package org.example.suino.service;

import lombok.RequiredArgsConstructor;
import org.example.suino.entity.Farrowing;
import org.example.suino.entity.ReproductiveCycle;
import org.example.suino.exception.EntityNotFoundException;
import org.example.suino.repository.FarrowingRepository;
import org.example.suino.web.dto.farrowing.FarrowingCreateDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class FarrowingService {

    private final FarrowingRepository farrowingRepository;
    private final ReproductiveCycleService reproductiveCycleService;

    public Farrowing findById(Long id) {
        return farrowingRepository.findById(id).orElseThrow(() -> new EntityNotFoundException(String.format("Farrowing not found with id: %s", id)));
    }

    public Farrowing save(FarrowingCreateDTO farrowingDTO) {
        ReproductiveCycle cycle = reproductiveCycleService.getCycleById(farrowingDTO.getCycleId());

        Farrowing farrowing = new Farrowing();
        farrowing.setBornAlive(farrowingDTO.getBornAlive());
        farrowing.setCycle(cycle);
        farrowing.setBornDate(farrowingDTO.getBornDate());
        farrowing.setTotalBorn(farrowingDTO.getTotalBorn());
        farrowing.setBornDeath(farrowingDTO.getBornDeath());

        return farrowingRepository.save(farrowing);
    }

    public Farrowing update(Farrowing farrowing) {
        return farrowingRepository.save(farrowing);
    }

    public void delete(Long id) {
        Farrowing farrowing = findById(id);
        farrowing.setIsActive(false);
        farrowing.setDeletedAt(LocalDateTime.now());
        farrowingRepository.save(farrowing);
    }
}
