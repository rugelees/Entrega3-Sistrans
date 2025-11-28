package com.sistrans.dto;

public class Rfc4UsoServicioDTO {
    private String tipoServicio;
    private Long numeroDeViajes;
    private Double porcentajeDelTotal;

    private String tipo;
    private String nivelTransporte;

    public String getTipoServicio() {
        if (nivelTransporte != null && !nivelTransporte.isEmpty()) {
            return tipo + " - " + nivelTransporte;
        }
        return tipo;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getNivelTransporte() {
        return nivelTransporte;
    }

    public void setNivelTransporte(String nivelTransporte) {
        this.nivelTransporte = nivelTransporte;
    }

    public Long getNumeroDeViajes() {
        return numeroDeViajes;
    }

    public void setNumeroDeViajes(Long numeroDeViajes) {
        this.numeroDeViajes = numeroDeViajes;
    }

    public Double getPorcentajeDelTotal() {
        return porcentajeDelTotal;
    }

    public void setPorcentajeDelTotal(Double porcentajeDelTotal) {
        this.porcentajeDelTotal = porcentajeDelTotal;
    }
}
