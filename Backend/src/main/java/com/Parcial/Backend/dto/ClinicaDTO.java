package com.Parcial.Backend.dto;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ClinicaDTO {
    private Long identificador;
    private String nombre;
    private String direccion;
    private Integer cantidadCamas;
    private String telefono;
    private String ciudad;
}

