package org.example.suino.repository;

import org.example.suino.entity.SowEvent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SowEventRepository extends JpaRepository<SowEvent, Long> {
    List<SowEvent> findAllBySow_Id(Long sowId);
}
