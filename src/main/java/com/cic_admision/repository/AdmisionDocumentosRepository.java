package com.cic_admision.repository;

import com.cic_admision.entity.AdmisionDocumentos;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AdmisionDocumentosRepository extends JpaRepository<AdmisionDocumentos, Long> {
}
