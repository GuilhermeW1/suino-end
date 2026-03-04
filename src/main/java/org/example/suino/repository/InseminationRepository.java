package org.example.suino.repository;

import org.example.suino.entity.Insemination;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InseminationRepository extends JpaRepository<Insemination, Long> {
    List<Insemination> findAllByCycleId(Long cycleId);
}
