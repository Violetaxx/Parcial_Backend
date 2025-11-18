package com.Parcial.Backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Data
public class Clinica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long identificador;

    private String nombre;
    private String direccion;
    private Integer cantidadCamas;
    private String telefono;
    private String ciudad;
    private LocalDate fechaCreacion;
}
