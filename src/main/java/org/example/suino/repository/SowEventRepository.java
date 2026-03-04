package org.example.suino.repository;

import org.example.suino.entity.SowEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SowEventRepository extends JpaRepository<SowEvent, Long> {
}
