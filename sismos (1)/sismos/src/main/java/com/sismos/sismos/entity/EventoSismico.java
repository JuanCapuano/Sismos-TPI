package com.sismos.sismos.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity

public class EventoSismico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    private LocalDateTime fechaHoraFin;
    private LocalDateTime fechaOcurrencia;
    private double latitudHipocentro;
    private double longitudHipocentro;
    private double longitudEpicentro;
    private double latitudEpicentro;
    private double magnitud;

    @OneToOne(cascade = CascadeType.ALL)
    private Estado estado;

    public EventoSismico() {
    }

    public EventoSismico(LocalDateTime fechaHoraFin, double magnitud, double latitudEpicentro, double longitudEpicentro, double longitudHipocentro, double latitudHipocentro, LocalDateTime fechaOcurrencia) {
        this.fechaHoraFin = fechaHoraFin;
        this.magnitud = magnitud;
        this.latitudEpicentro = latitudEpicentro;
        this.longitudEpicentro = longitudEpicentro;
        this.longitudHipocentro = longitudHipocentro;
        this.latitudHipocentro = latitudHipocentro;
        this.fechaOcurrencia = fechaOcurrencia;
    }

    public LocalDateTime getFechaHoraFin() {
        return fechaHoraFin;
    }

    public void setFechaHoraFin(LocalDateTime fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public LocalDateTime getFechaOcurrencia() {
        return fechaOcurrencia;
    }

    public void setFechaOcurrencia(LocalDateTime fechaOcurrencia) {
        this.fechaOcurrencia = fechaOcurrencia;
    }

    public double getLatitudHipocentro() {
        return latitudHipocentro;
    }

    public void setLatitudHipocentro(double latitudHipocentro) {
        this.latitudHipocentro = latitudHipocentro;
    }

    public double getLongitudHipocentro() {
        return longitudHipocentro;
    }

    public void setLongitudHipocentro(double longitudHipocentro) {
        this.longitudHipocentro = longitudHipocentro;
    }

    public double getMagnitud() {
        return magnitud;
    }

    public void setMagnitud(double magnitud) {
        this.magnitud = magnitud;
    }

    public double getLongitudEpicentro() {
        return longitudEpicentro;
    }

    public void setLongitudEpicentro(double longitudEpicentro) {
        this.longitudEpicentro = longitudEpicentro;
    }

    public double getLatitudEpicentro() {
        return latitudEpicentro;
    }

    public void setLatitudEpicentro(double latitudEpicentro) {
        this.latitudEpicentro = latitudEpicentro;
    }

    public String getDatosPrincipales() {
        return "Fecha: " + getFechaOcurrencia() +
                ", Latitud Hipocentro: " + getLatitudHipocentro() +
                ", Longitud Hipocentro: " + getLongitudHipocentro() +
                ", Magnitud: " + getMagnitud() +
                ", Latitud Epicentro: " + getLatitudEpicentro() +
                ", Longitud Epicentro: " + getLongitudEpicentro();
    }


    public boolean esAutoDetectado(){
        return estado.esAutoDetectado();
    }

    public boolean esPendienteDeRevision(){
        return estado.esPendienteDeRevision();
    }


}



