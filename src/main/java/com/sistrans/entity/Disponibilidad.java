package com.sistrans.entity;

import java.time.LocalDate;

public class Disponibilidad {
    private Long id;
    private LocalDate dia;
    private String franjaHoraria;
    private String tipoTransporte;

    public Disponibilidad() {
    }

    public Disponibilidad(Long id, LocalDate dia, String franjaHoraria, String tipoTransporte) {
        this.id = id;
        this.dia = dia;
        this.franjaHoraria = franjaHoraria;
        this.tipoTransporte = tipoTransporte;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDia() {
        return dia;
    }

    public void setDia(LocalDate dia) {
        this.dia = dia;
    }

    public String getFranjaHoraria() {
        return franjaHoraria;
    }

    public void setFranjaHoraria(String franjaHoraria) {
        this.franjaHoraria = franjaHoraria;
    }

    public String getTipoTransporte() {
        return tipoTransporte;
    }

    public void setTipoTransporte(String tipoTransporte) {
        this.tipoTransporte = tipoTransporte;
    }
}
