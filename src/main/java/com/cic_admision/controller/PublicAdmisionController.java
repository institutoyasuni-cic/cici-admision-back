package com.cic_admision.controller;

import com.cic_admision.entity.AdmisionRegistros;
import com.cic_admision.entity.AdmisionTiposDocumento;
import com.cic_admision.service.AdmisionService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/v1/public/admision")
@RequiredArgsConstructor
public class PublicAdmisionController {

    private final AdmisionService admisionService;
    private final ObjectMapper objectMapper;

    @GetMapping("/tipos-documento")
    public ResponseEntity<List<AdmisionTiposDocumento>> listarTipos() {
        return ResponseEntity.ok(admisionService.listarTiposDocumento());
    }

    @PostMapping(value = "/registrar", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> registrar(
            @RequestPart("datos") String datosJson,
            @RequestPart(value = "files", required = false) List<MultipartFile> files,
            @RequestPart(value = "tipoIds", required = false) List<Integer> tipoIds) {
        try {
            AdmisionRegistros registro = objectMapper.readValue(datosJson, AdmisionRegistros.class);
            AdmisionRegistros guardado = admisionService.registrar(registro, files, tipoIds);
            return ResponseEntity.status(HttpStatus.CREATED).body(guardado);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Error al procesar el registro: " + e.getMessage());
        }
    }
}
