package com.tecsup.gestionpedidos.repository;

import com.tecsup.gestionpedidos.model.AuditoriaLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuditoriaLogRepository extends JpaRepository<AuditoriaLog, Long> {
}