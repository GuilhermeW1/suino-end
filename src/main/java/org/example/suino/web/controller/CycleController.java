package org.example.suino.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.suino.entity.ReproductiveCycle;
import org.example.suino.service.ReproductiveCycleService;
import org.example.suino.web.dto.reproductiveCycle.ReproductiveCycleCreateDTO;
import org.example.suino.web.dto.reproductiveCycle.ReproductiveCycleMapper;
import org.example.suino.web.dto.reproductiveCycle.ReproductiveCycleResponseDTO;
import org.example.suino.web.dto.reproductiveCycle.ReproductiveCycleUpdateDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/cycle")
public class CycleController {

     private final ReproductiveCycleService cycleService;
     private final ReproductiveCycleMapper cycleMapper;

     @PostMapping
     public ResponseEntity<ReproductiveCycleResponseDTO> createCycle(@Valid @RequestBody ReproductiveCycleCreateDTO createDTO) {
          ReproductiveCycle cycle = cycleService.createCycle(createDTO);
          ReproductiveCycleResponseDTO responseDTO = cycleMapper.toReproductiveCycleResponseDTO(cycle);
          return ResponseEntity.ok().body(responseDTO);
     }

     @GetMapping("/{id}")
     public ResponseEntity<ReproductiveCycleResponseDTO> getCycleBySowId(@PathVariable Long id) {
          ReproductiveCycle cycle = cycleService.getCycleBySowId(id);
          return ResponseEntity.ok().body(cycleMapper.toReproductiveCycleResponseDTO(cycle));
     }

     @GetMapping
     public ResponseEntity<List<ReproductiveCycleResponseDTO>> getAllActiveCycles() {
          List<ReproductiveCycle> cycles = cycleService.getActiveCycles();
          List<ReproductiveCycleResponseDTO> response = cycles.stream().map(cycleMapper::toReproductiveCycleResponseDTO).toList();
          return ResponseEntity.ok().body(response);
     }

     @PutMapping
     public ResponseEntity<ReproductiveCycleResponseDTO> updateCycle(@Valid @RequestBody ReproductiveCycleUpdateDTO updateDTO) {
          ReproductiveCycle cycle = cycleService.updateCycle(updateDTO);
          ReproductiveCycleResponseDTO response = cycleMapper.toReproductiveCycleResponseDTO(cycle);
          return ResponseEntity.ok().body(response);
     }

     @DeleteMapping("/{id}")
     public ResponseEntity<Void> deleteCycle(@PathVariable Long id) {
          return null;
     }
}
