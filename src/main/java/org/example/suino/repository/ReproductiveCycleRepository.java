package org.example.suino.repository;

import org.example.suino.entity.ReproductiveCycle;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReproductiveCycleRepository extends JpaRepository<ReproductiveCycle, Long> {
    ReproductiveCycle getBySow_Id(Long sowId);

    List<ReproductiveCycle> findAllByIsActiveTrue();
}
