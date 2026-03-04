package org.example.suino.service;

import lombok.RequiredArgsConstructor;
import org.example.suino.entity.Insemination;
import org.example.suino.entity.ReproductiveCycle;
import org.example.suino.exception.EntityNotFoundException;
import org.example.suino.repository.InseminationRepository;
import org.example.suino.repository.ReproductiveCycleRepository;
import org.example.suino.web.dto.insemination.InseminationCreateDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InseminationService {
    private final InseminationRepository inseminationRepository;
    private final ReproductiveCycleRepository reproductiveCycleRepository;

    public Insemination save(InseminationCreateDTO inseminationDTO) {
        Insemination insemination = new Insemination();
        ReproductiveCycle reproductiveCycle = reproductiveCycleRepository.findById(inseminationDTO.getCycleId()).orElseThrow(
                () -> new EntityNotFoundException(String.format("ReproductiveCycle with id %s not found", inseminationDTO.getCycleId()))
        );
        insemination.setInseminationDate(inseminationDTO.getInseminationDate());
        insemination.setTato(inseminationDTO.getTato());
        insemination.setCycle(reproductiveCycle);
        insemination.setIsActive(true);

        return inseminationRepository.save(insemination);
    }

    public List<Insemination> findAllBySowId(Long cycleId) {
        return inseminationRepository.findAllByCycleId(cycleId);
    }

    public Insemination findById(Long id) {
        return inseminationRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException(String.format("Insemination with id %s not found", id))
        );
    }

    public List<Insemination> findAll() {
        return inseminationRepository.findAll();
    }
}
