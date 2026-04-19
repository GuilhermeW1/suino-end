package org.example.suino.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.suino.entity.Sow;
import org.example.suino.exception.EntityNotFoundException;
import org.example.suino.repository.SowRepository;
import org.example.suino.web.dto.sow.SowCreateDTO;
import org.example.suino.web.dto.sow.SowUpdateDTO;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class SowService {
    private final SowRepository sowRepository;

    public List<Sow> getAllActive() {
        return sowRepository.findAll();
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
        sow.setEarTag(sowCreateDto.earTag());
        sow.setArrivalDate(sowCreateDto.arrivalDate());
        sow.setTitsNumber(sowCreateDto.titsNumber());
        return sowRepository.save(sow);
    }

    @Transactional
    public Sow update(SowUpdateDTO sowDTO) {
        Sow sow =sowRepository.findById(sowDTO.id()).orElseThrow(
                () -> new EntityNotFoundException(String.format("Sow with id %s not found", sowDTO.id()))
        );

        sow.setArrivalDate(sowDTO.arrivalDate());
        sow.setTitsNumber(sowDTO.titsNumber());

        return sowRepository.save(sow);
    }

    public void delete(Long id) {
        Sow sow = sowRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException(String.format("Sow with id %s not found", id))
        );

        sowRepository.delete(sow);
    }
}
