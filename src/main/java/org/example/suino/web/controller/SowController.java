package org.example.suino.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.suino.entity.Sow;
import org.example.suino.service.SowService;
import org.example.suino.web.dto.sow.SowCreateDTO;
import org.example.suino.web.dto.sow.SowMapper;
import org.example.suino.web.dto.sow.SowResponseDTO;
import org.example.suino.web.dto.sow.SowUpdateDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/sow")
public class SowController {

    private final SowService sowService;
    private final SowMapper sowMapper;

    @GetMapping
    public ResponseEntity<List<SowResponseDTO>> findAllActive() {
        List<Sow> sows = sowService.getAllActive();
        List<SowResponseDTO> response = sows.stream().map(sowMapper::toSowResponseDto).collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<SowResponseDTO> save(@Valid @RequestBody SowCreateDTO sowCreateDto) {
        Sow sow = sowService.save(sowCreateDto);
        return ResponseEntity.ok(sowMapper.toSowResponseDto(sow));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@Valid @PathVariable Long id) {
        sowService.disableBySowById(id);
        return ResponseEntity.ok().build();
    }

    @PutMapping
    public ResponseEntity<SowResponseDTO> update(@Valid @RequestBody SowUpdateDTO sowUpdateDto) {
        Sow sow = sowService.update(sowUpdateDto);
        return ResponseEntity.ok(sowMapper.toSowResponseDto(sow));
    }

}
