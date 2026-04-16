package com.cic_admision.service;

import com.cic_admision.entity.AdmisionDocumentos;
import com.cic_admision.entity.AdmisionRegistros;
import com.cic_admision.entity.AdmisionTiposDocumento;
import com.cic_admision.repository.AdmisionDocumentosRepository;
import com.cic_admision.repository.AdmisionRegistrosRepository;
import com.cic_admision.repository.AdmisionTiposDocumentoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AdmisionService {

    private final AdmisionRegistrosRepository registrosRepository;
    private final AdmisionDocumentosRepository documentosRepository;
    private final AdmisionTiposDocumentoRepository tiposDocumentoRepository;

    @Value("${app.upload.dir:./uploads/admisiones}")
    private String uploadDir;

    public List<AdmisionTiposDocumento> listarTiposDocumento() {
        return tiposDocumentoRepository.findByActivoTrue();
    }

    @Transactional
    public AdmisionRegistros registrar(AdmisionRegistros registro, List<MultipartFile> files, List<Integer> tipoIds) throws IOException {
        // 1. Guardar Registro Principal
        AdmisionRegistros guardado = registrosRepository.save(registro);

        // 2. Procesar Archivos
        if (files != null && !files.isEmpty()) {
            Path root = Paths.get(uploadDir, guardado.getNumeroDocumento());
            if (!Files.exists(root)) {
                Files.createDirectories(root);
            }

            for (int i = 0; i < files.size(); i++) {
                MultipartFile file = files.get(i);
                Integer tipoId = (tipoIds != null && i < tipoIds.size()) ? tipoIds.get(i) : null;

                if (file != null && !file.isEmpty()) {
                    String extension = getExtension(file.getOriginalFilename());
                    String nuevoNombre = UUID.randomUUID().toString() + extension;
                    Path path = root.resolve(nuevoNombre);
                    Files.copy(file.getInputStream(), path);

                    AdmisionDocumentos doc = new AdmisionDocumentos();
                    doc.setAdmision(guardado);
                    doc.setNombreArchivo(file.getOriginalFilename());
                    doc.setRutaRelativa(guardado.getNumeroDocumento() + "/" + nuevoNombre);
                    
                    if (tipoId != null) {
                        tiposDocumentoRepository.findById(tipoId).ifPresent(doc::setTipoDocumento);
                    }
                    
                    documentosRepository.save(doc);
                }
            }
        }

        return guardado;
    }

    private String getExtension(String filename) {
        if (filename == null || !filename.contains(".")) return "";
        return filename.substring(filename.lastIndexOf("."));
    }
}
