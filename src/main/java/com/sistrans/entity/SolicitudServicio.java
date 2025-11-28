package com.sistrans.entity;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

public class SolicitudServicio {
    @JsonProperty("cedula_solicitante")
    private Long cedulaSolicitante;

    @JsonProperty("direccion_partida")
    private String direccionPartida;
    @JsonProperty("ciudad_partida")
    private String ciudadPartida;
    @JsonProperty("latitud_partida")
    private String latitudPartida;
    @JsonProperty("longitud_partida")
    private String longitudPartida;

    @JsonProperty("direccion_destino")
    private String direccionDestino;
    @JsonProperty("ciudad_destino")
    private String ciudadDestino;
    @JsonProperty("latitud_destino")
    private String latitudDestino;
    @JsonProperty("longitud_destino")
    private String longitudDestino;

    @JsonProperty("tipo_servicio")
    private String tipoServicio;

    @JsonProperty("metodo_pago")
    private String metodoPago;

    @JsonProperty("numero_tarjeta")
    private String numeroTarjeta;

    @JsonProperty("nivel_transporte")
    private String nivelTransporte;
    @JsonProperty("nombre_restaurante")
    private String nombreRestaurante;
    @JsonProperty("peso_carga")
    private Double pesoCarga;

    public Long getCedulaSolicitante() {
        return cedulaSolicitante;
    }

    public void setCedulaSolicitante(Long cedulaSolicitante) {
        this.cedulaSolicitante = cedulaSolicitante;
    }

    public String getDireccionPartida() {
        return direccionPartida;
    }

    public void setDireccionPartida(String direccionPartida) {
        this.direccionPartida = direccionPartida;
    }

    public String getCiudadPartida() {
        return ciudadPartida;
    }

    public void setCiudadPartida(String ciudadPartida) {
        this.ciudadPartida = ciudadPartida;
    }

    public String getLatitudPartida() {
        return latitudPartida;
    }

    public void setLatitudPartida(String latitudPartida) {
        this.latitudPartida = latitudPartida;
    }

    public String getLongitudPartida() {
        return longitudPartida;
    }

    public void setLongitudPartida(String longitudPartida) {
        this.longitudPartida = longitudPartida;
    }

    public String getDireccionDestino() {
        return direccionDestino;
    }

    public void setDireccionDestino(String direccionDestino) {
        this.direccionDestino = direccionDestino;
    }

    public String getCiudadDestino() {
        return ciudadDestino;
    }

    public void setCiudadDestino(String ciudadDestino) {
        this.ciudadDestino = ciudadDestino;
    }

    public String getLatitudDestino() {
        return latitudDestino;
    }

    public void setLatitudDestino(String latitudDestino) {
        this.latitudDestino = latitudDestino;
    }

    public String getLongitudDestino() {
        return longitudDestino;
    }

    public void setLongitudDestino(String longitudDestino) {
        this.longitudDestino = longitudDestino;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(String metodoPago) {
        this.metodoPago = metodoPago;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public String getNumeroTarjeta() {
        return numeroTarjeta;
    }

    public void setNumeroTarjeta(String numeroTarjeta) {
        this.numeroTarjeta = numeroTarjeta;
    }

    public String getNivelTransporte() {
        return nivelTransporte;
    }

    public void setNivelTransporte(String nivelTransporte) {
        this.nivelTransporte = nivelTransporte;
    }

    public String getNombreRestaurante() {
        return nombreRestaurante;
    }

    public void setNombreRestaurante(String nombreRestaurante) {
        this.nombreRestaurante = nombreRestaurante;
    }

    public Double getPesoCarga() {
        return pesoCarga;
    }

    public void setPesoCarga(Double pesoCarga) {
        this.pesoCarga = pesoCarga;
    }
}
