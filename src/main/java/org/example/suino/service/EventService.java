package org.example.suino.service;

import lombok.RequiredArgsConstructor;
import org.example.suino.entity.Sow;
import org.example.suino.entity.SowEvent;
import org.example.suino.entity.Vaccine;
import org.example.suino.repository.SowEventRepository;
import org.example.suino.web.dto.event.VaccineCreateDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {
    private final SowEventRepository sowEventRepository;
    private final SowService sowService;

    public List<SowEvent> getBySowId(Long id) {
        sowService.getById(id);

        return sowEventRepository.findAllBySow_Id(id);
    }

    public SowEvent createVaccine(Long sowId, VaccineCreateDTO event) {
        Sow sow = sowService.getById(sowId);
        Vaccine vaccine = new Vaccine();

        vaccine.setEventDate(event.eventDate());
        vaccine.setDescription(event.description());
        vaccine.setSow(sow);
        vaccine.setVaccineName(event.vaccineName());

         return sowEventRepository.save(vaccine);
    }
}
