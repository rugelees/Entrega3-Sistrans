package com.sistrans.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Document(collection = "servicios")
public class Servicio {

    @Id
    private Long id; // Manual Long ID to match UI requirements

    private LocalDateTime fechaHoraInicio;
    private LocalDateTime fechaHoraFin;
    private String distancia;
    private Double costoTotal;
    private String tipo;

    private Long cedulaSolicitante;
    private Long cedulaConductor;
    private String placaVehiculo;

    // Embedded points
    private PuntoTrayecto puntoPartida;
    private List<PuntoTrayecto> puntosDestino = new ArrayList<>();

    private String tarjetaCredito;

    // Subtype specific fields
    private String nivelTransporte; // For TRANSPORTE_PASAJEROS
    private String nombreRestaurante; // For ENTREGA_COMIDA
    private Double pesoCarga; // For TRANSPORTE_MERCANCIA // Number only, or masked

    public Servicio() {
    }

    public Servicio(Long id, LocalDateTime fechaHoraInicio, LocalDateTime fechaHoraFin,
            String distancia, Double costoTotal, String tipo, Long cedulaSolicitante,
            Long cedulaConductor, String placaVehiculo, PuntoTrayecto puntoPartida, String tarjetaCredito) {
        this.id = id;
        this.fechaHoraInicio = fechaHoraInicio;
        this.fechaHoraFin = fechaHoraFin;
        this.distancia = distancia;
        this.costoTotal = costoTotal;
        this.tipo = tipo;
        this.cedulaSolicitante = cedulaSolicitante;
        this.cedulaConductor = cedulaConductor;
        this.placaVehiculo = placaVehiculo;
        this.puntoPartida = puntoPartida;
        this.tarjetaCredito = tarjetaCredito;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getFechaHoraInicio() {
        return fechaHoraInicio;
    }

    public void setFechaHoraInicio(LocalDateTime fechaHoraInicio) {
        this.fechaHoraInicio = fechaHoraInicio;
    }

    public LocalDateTime getFechaHoraFin() {
        return fechaHoraFin;
    }

    public void setFechaHoraFin(LocalDateTime fechaHoraFin) {
        this.fechaHoraFin = fechaHoraFin;
    }

    public String getDistancia() {
        return distancia;
    }

    public void setDistancia(String distancia) {
        this.distancia = distancia;
    }

    public Double getCostoTotal() {
        return costoTotal;
    }

    public void setCostoTotal(Double costoTotal) {
        this.costoTotal = costoTotal;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Long getCedulaSolicitante() {
        return cedulaSolicitante;
    }

    public void setCedulaSolicitante(Long cedulaSolicitante) {
        this.cedulaSolicitante = cedulaSolicitante;
    }

    public Long getCedulaConductor() {
        return cedulaConductor;
    }

    public void setCedulaConductor(Long cedulaConductor) {
        this.cedulaConductor = cedulaConductor;
    }

    public String getPlacaVehiculo() {
        return placaVehiculo;
    }

    public void setPlacaVehiculo(String placaVehiculo) {
        this.placaVehiculo = placaVehiculo;
    }

    public PuntoTrayecto getPuntoPartida() {
        return puntoPartida;
    }

    public void setPuntoPartida(PuntoTrayecto puntoPartida) {
        this.puntoPartida = puntoPartida;
    }

    public List<PuntoTrayecto> getPuntosDestino() {
        return puntosDestino;
    }

    public void setPuntosDestino(List<PuntoTrayecto> puntosDestino) {
        this.puntosDestino = puntosDestino;
    }

    public String getTarjetaCredito() {
        return tarjetaCredito;
    }

    public void setTarjetaCredito(String tarjetaCredito) {
        this.tarjetaCredito = tarjetaCredito;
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
