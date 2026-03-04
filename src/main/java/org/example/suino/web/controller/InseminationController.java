package org.example.suino.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.suino.entity.Insemination;
import org.example.suino.service.InseminationService;
import org.example.suino.web.dto.insemination.InseminationCreateDTO;
import org.example.suino.web.dto.insemination.InseminationMapper;
import org.example.suino.web.dto.insemination.InseminationResponseDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/insemination")
public class InseminationController {
    private final InseminationService inseminationService;
    private final InseminationMapper inseminationMapper;

    @PostMapping
    public ResponseEntity<InseminationResponseDTO> save(@RequestBody @Valid InseminationCreateDTO inseminationDTO){
        Insemination insemination = inseminationService.save(inseminationDTO);
        InseminationResponseDTO inseminationResponseDTO = inseminationMapper.toInseminationResponseDTO(insemination);

        return ResponseEntity.ok(inseminationResponseDTO);
    }

    @GetMapping("/{id}")
    public ResponseEntity<InseminationResponseDTO> get(@PathVariable Long id){
        Insemination  insemination = inseminationService.findById(id);
        InseminationResponseDTO response =  inseminationMapper.toInseminationResponseDTO(insemination);

        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<List<InseminationResponseDTO>> getAll(){
        List<Insemination> inseminations = inseminationService.findAll();
        List<InseminationResponseDTO> response = inseminations.stream().map(inseminationMapper::toInseminationResponseDTO).toList();

        return ResponseEntity.ok(response);
    }

}
