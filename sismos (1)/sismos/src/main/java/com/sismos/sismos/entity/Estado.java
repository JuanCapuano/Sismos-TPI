package com.sismos.sismos.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Estado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String ambito;
    private String nombreEstado;

    public Estado() {}

    public Estado(String ambito, String nombreEstado) {
        this.ambito = ambito;
        this.nombreEstado = nombreEstado;
    }

    public boolean esAutoDetectado(){
        return "autodetectado".equalsIgnoreCase(nombreEstado);

    }

    public boolean esPendienteDeRevision(){
        return "pendienteDeRevision".equalsIgnoreCase(nombreEstado);

    }


}


