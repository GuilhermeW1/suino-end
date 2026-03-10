package org.example.suino.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.suino.entity.SowEvent;
import org.example.suino.entity.Vaccine;
import org.example.suino.service.EventService;
import org.example.suino.service.SowService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/sow/{sowId}/event")
@RequiredArgsConstructor
public class EventsController {
    private final SowService sowService;
    private final EventService eventService;

    @GetMapping()
    public ResponseEntity<List<SowEvent>> getEventsBySowId(@Valid @PathVariable Long sowId) {
        List<SowEvent> events = eventService.getBySowId(sowId);

        return ResponseEntity.ok(events);
    }

    @PostMapping("/vaccine")
    public ResponseEntity<SowEvent> addVaccine(
            @Valid
            @PathVariable Long sowId,
            @RequestBody Vaccine vaccine)
    {
        return ResponseEntity.ok(eventService.createVaccine(sowId, vaccine));
    }
}
