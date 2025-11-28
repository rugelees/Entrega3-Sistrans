package com.sistrans.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistrans.dto.PuntoTrayectoDTO;
import com.sistrans.entity.PuntoTrayecto;
import com.sistrans.repository.PuntoTrayectoRepository;

@Service
public class PuntoTrayectoService {

    @Autowired
    private PuntoTrayectoRepository puntoTrayectoRepository;

    @Transactional
    public Long crearPuntoTrayecto(PuntoTrayectoDTO puntoDTO) {
        // Generate ID if not present? Or use sequence?
        // For simplicity, we'll assume auto-generation or random for now if null,
        // but UI says "IDs 1-20 pre-poblados". New ones should be > 20.
        // We can find max ID and increment.

        Long newId = puntoDTO.getIdPunto();
        if (newId == null) {
            // Simple auto-increment simulation
            newId = puntoTrayectoRepository.count() + 1;
        }

        PuntoTrayecto punto = new PuntoTrayecto();
        punto.setIdPunto(newId);
        punto.setDireccion(puntoDTO.getDireccion());
        punto.setCiudad(puntoDTO.getCiudad());
        punto.setCoordenadas(puntoDTO.getCoordenadas());
        punto.setTipoPunto(puntoDTO.getTipoPunto());

        puntoTrayectoRepository.save(punto);
        return newId;
    }
}
