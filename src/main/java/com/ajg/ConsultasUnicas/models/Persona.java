package com.ajg.ConsultasUnicas.models;

import java.time.LocalDate;

import lombok.Data;

@Data
public class Persona {

    private String rfc;
    private String nombre;
    private String direccion;
    private LocalDate fechaConsulta;

}


