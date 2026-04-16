package com.cic_admision.repository;

import com.cic_admision.entity.AdmisionTiposDocumento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AdmisionTiposDocumentoRepository extends JpaRepository<AdmisionTiposDocumento, Integer> {
    List<AdmisionTiposDocumento> findByActivoTrue();
}
