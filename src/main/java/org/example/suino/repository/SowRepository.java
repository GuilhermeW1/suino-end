package org.example.suino.repository;

import org.example.suino.entity.Sow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SowRepository extends JpaRepository<Sow, Long> {

    Optional<Sow> findByEarTag(String earTag);

    List<Sow> findAllByIsActiveTrue();

    void deleteSowById(Long id);
}
