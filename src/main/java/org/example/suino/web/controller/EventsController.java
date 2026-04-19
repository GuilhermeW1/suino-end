package org.example.suino.web.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.suino.entity.SowEvent;
import org.example.suino.service.EventService;
import org.example.suino.service.SowService;
import org.example.suino.web.dto.event.EventMapper;
import org.example.suino.web.dto.event.SowEventDto;
import org.example.suino.web.dto.event.VaccineCreateDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/sows/{sowId}/events")
@RequiredArgsConstructor
public class EventsController {
    private final SowService sowService;
    private final EventService eventService;
    private final EventMapper eventMapper;

    @GetMapping()
    public ResponseEntity<List<SowEvent>> getEventsBySowId(@Valid @PathVariable Long sowId) {
        List<SowEvent> events = eventService.getBySowId(sowId);

        return ResponseEntity.ok(events);
    }

    @PostMapping("/vaccine")
    public ResponseEntity<SowEventDto> addVaccine(
            @Valid
            @PathVariable Long sowId,
            @RequestBody VaccineCreateDTO vaccine)
    {
        var event = eventService.createVaccine(sowId, vaccine);
        return ResponseEntity.ok(eventMapper.toSowEventDto(event));
    }
}
