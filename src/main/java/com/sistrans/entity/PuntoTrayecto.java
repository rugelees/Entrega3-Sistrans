package com.sistrans.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "puntos")
public class PuntoTrayecto {

    @Id
    private Long idPunto; // Using Long to match UI/Legacy IDs. In Mongo usually String/ObjectId, but we
                          // can use Long if we manage it.
    // Or we can change to String and update UI? UI sends numbers.
    // Let's stick to Long for now and assume we generate it or use a sequence.
    // For simplicity in migration, we can assume the user provides it or we
    // auto-increment (hard in Mongo).
    // Given the "Puntos pre-poblados: IDs 1-20" in UI, Long is expected.

    private String direccion;
    private String ciudad;
    private String coordenadas;
    private String tipoPunto;

    public PuntoTrayecto() {
    }

    public PuntoTrayecto(Long idPunto, String direccion, String ciudad, String coordenadas, String tipoPunto) {
        this.idPunto = idPunto;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.coordenadas = coordenadas;
        this.tipoPunto = tipoPunto;
    }

    public Long getIdPunto() {
        return idPunto;
    }

    public void setIdPunto(Long idPunto) {
        this.idPunto = idPunto;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public String getCoordenadas() {
        return coordenadas;
    }

    public void setCoordenadas(String coordenadas) {
        this.coordenadas = coordenadas;
    }

    public String getTipoPunto() {
        return tipoPunto;
    }

    public void setTipoPunto(String tipoPunto) {
        this.tipoPunto = tipoPunto;
    }
}
