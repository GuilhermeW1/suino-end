package org.example.suino.service;

import lombok.RequiredArgsConstructor;
import org.example.suino.entity.ReproductiveCycle;
import org.example.suino.entity.Sow;
import org.example.suino.exception.EntityNotFoundException;
import org.example.suino.repository.ReproductiveCycleRepository;
import org.example.suino.repository.SowRepository;
import org.example.suino.web.dto.reproductiveCycle.ReproductiveCycleCreateDTO;
import org.example.suino.web.dto.reproductiveCycle.ReproductiveCycleUpdateDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReproductiveCycleService {

    private final ReproductiveCycleRepository reproductiveCycleRepository;
    private final SowRepository sowRepository;

    public ReproductiveCycle createCycle(ReproductiveCycleCreateDTO createDTO) {
        Sow sow = sowRepository.findById(createDTO.getSowId()).orElseThrow(
                () -> new EntityNotFoundException(String.format("Sow with id %s not found", createDTO.getSowId()))
        );

        if (sow == null) {
            throw new EntityNotFoundException(String.format("Sow with id %s not found", createDTO.getSowId()));
        }

        ReproductiveCycle reproductiveCycle = new ReproductiveCycle();
        reproductiveCycle.setStartDate(createDTO.getStartDate());
        reproductiveCycle.setSow(sow);
        reproductiveCycle.setIsActive(true);
        return  reproductiveCycleRepository.save(reproductiveCycle);
    }

    //TODO: parece redundante
    public ReproductiveCycle getCycleBySowId(Long sowId) {
        Sow sow = sowRepository.findById(sowId).orElseThrow(
                () -> new EntityNotFoundException(String.format("Sow with id %s not found", sowId))
        );

        if (sow == null) {
            throw new EntityNotFoundException(String.format("Sow with id %s not found", sowId));
        }

        return reproductiveCycleRepository.getBySow_Id(sowId);
    }

    public ReproductiveCycle getCycleById(Long cycleId) {
        return reproductiveCycleRepository.findById(cycleId).orElseThrow(
                () -> new EntityNotFoundException(String.format("Cycle with id %s not found", cycleId))
        );
    }

    public List<ReproductiveCycle> getActiveCycles() {
        return reproductiveCycleRepository.findAllByIsActiveTrue();
    }

    public void disableCycle(Long cycleId) {
        ReproductiveCycle reproductiveCycle = getCycleById(cycleId);

        reproductiveCycle.setIsActive(false);
        reproductiveCycle.setEndDate(LocalDateTime.now());
        reproductiveCycleRepository.save(reproductiveCycle);
    }

    public void disableCycleBySowId(Long sowId) {
        ReproductiveCycle reproductiveCycle = getCycleBySowId(sowId);
        reproductiveCycle.setIsActive(false);
        reproductiveCycle.setEndDate(LocalDateTime.now());
        reproductiveCycleRepository.save(reproductiveCycle);
    }

    public ReproductiveCycle updateCycle(ReproductiveCycleUpdateDTO cycleDTO) {
        ReproductiveCycle cycle = reproductiveCycleRepository.findById(cycleDTO.getId()).orElseThrow(
                () -> new EntityNotFoundException(String.format("Cycle with id %s not found", cycleDTO.getId()))
        );

        cycle.setStartDate(cycleDTO.getStartDate());
        cycle.setEndDate(cycleDTO.getEndDate());
        return  reproductiveCycleRepository.save(cycle);
    }
}
