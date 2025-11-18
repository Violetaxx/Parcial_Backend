package com.Parcial.Backend.service.convertidor;
//aqui se convierte de entity a DTO :D
import com.Parcial.Backend.dto.ClinicaDTO;
import com.Parcial.Backend.entity.Clinica;
import com.Parcial.Backend.repository.ClinicaRepository;
import com.Parcial.Backend.service.ClinicaService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class ClinicaServiceConv implements ClinicaService{

    private final ClinicaRepository repository;
    private final ModelMapper modelMapper;

    @Override
    public ClinicaDTO crearClinica(ClinicaDTO dto) {
        Clinica clinica = modelMapper.map(dto, Clinica.class);
        clinica = repository.save(clinica);
        return modelMapper.map(clinica, ClinicaDTO.class);
    }

    @Override
    public List<ClinicaDTO> listarClinicas() {
        return repository.findAll()
                .stream()
                .map(c -> modelMapper.map(c, ClinicaDTO.class))
                .collect(Collectors.toList());
    }
}

