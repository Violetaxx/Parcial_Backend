package com.Parcial.Backend.controller;

import com.Parcial.Backend.dto.ClinicaDTO;
import com.Parcial.Backend.service.ClinicaService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/clinicas")
@CrossOrigin("*")
@RequiredArgsConstructor
public class ClinicaController {

    private final ClinicaService service;

    @PostMapping
    public ClinicaDTO crear(@RequestBody ClinicaDTO dto) {
        return service.crearClinica(dto);
    }

    @GetMapping
    public List<ClinicaDTO> listar() {
        return service.listarClinicas();
    }
}
