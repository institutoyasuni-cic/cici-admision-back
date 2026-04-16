package com.cic_admision.repository;

import com.cic_admision.entity.AdmisionRegistros;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AdmisionRegistrosRepository extends JpaRepository<AdmisionRegistros, Long> {
    Optional<AdmisionRegistros> findByNumeroDocumento(String numeroDocumento);
}
