package com.Parcial.Backend.service;

import com.Parcial.Backend.dto.ClinicaDTO;

import java.util.List;

public interface ClinicaService {

    ClinicaDTO crearClinica(ClinicaDTO dto);
    List<ClinicaDTO> listarClinicas();
}


