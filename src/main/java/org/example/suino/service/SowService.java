package org.example.suino.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.suino.entity.Sow;
import org.example.suino.exception.EntityNotFoundException;
import org.example.suino.repository.SowRepository;
import org.example.suino.web.dto.sow.SowCreateDTO;
import org.example.suino.web.dto.sow.SowUpdateDTO;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SowService {
    private final SowRepository sowRepository;
    private final ReproductiveCycleService reproductiveCycleService;

    public List<Sow> getAllActive() {
        return sowRepository.findAllByIsActiveTrue();
    }

    public Sow getById(Long id) {
            return sowRepository.findById(id).orElseThrow(
                    () -> new EntityNotFoundException(String.format("Sow with id %s not found", id))
            );
    }

    public Sow getByEarTag(String earTag) {
        return sowRepository.findByEarTag(earTag).orElseThrow(
                () -> new EntityNotFoundException(String.format("Sow with earTag %s not found", earTag))
        );
    }

    public Sow save(SowCreateDTO sowCreateDto) {
        Sow sow = new Sow();
        sow.setIsActive(true);
        sow.setEarTag(sowCreateDto.getEarTag());
        sow.setArrivalDate(sowCreateDto.getArrivalDate());
        sow.setTitsNumber(sowCreateDto.getTitsNumber());
        return sowRepository.save(sow);
    }

    @Transactional
    public Sow update(SowUpdateDTO sowDTO) {
        Sow sow =sowRepository.findById(sowDTO.getId()).orElseThrow(
                () -> new EntityNotFoundException(String.format("Sow with id %s not found", sowDTO.getId()))
        );

        sow.setArrivalDate(sowDTO.getArrivalDate());
        sow.setTitsNumber(sowDTO.getTitsNumber());

        return sowRepository.save(sow);
    }

    @Transactional
    public void disableBySowById(Long id) {
        Sow sow = getById(id);
        sow.setIsActive(false);
        sow.setDeletedAt(LocalDateTime.now());

        reproductiveCycleService.disableCycleBySowId(sow.getId());

        sowRepository.save(sow);
    }
}
