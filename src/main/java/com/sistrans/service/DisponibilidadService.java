package com.sistrans.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistrans.dto.DisponibilidadDTO;
import com.sistrans.entity.Disponibilidad;
import com.sistrans.entity.Usuario;
import com.sistrans.entity.Vehiculo;
import com.sistrans.repository.UsuarioRepository;
import com.sistrans.exception.AppLogicException;

import java.util.Optional;

@Service
public class DisponibilidadService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Transactional
    public Long crearDisponibilidad(DisponibilidadDTO disponibilidadDTO) {
        if (disponibilidadDTO.getCedulaConductor() == null) {
            throw new AppLogicException("La cédula del conductor es requerida");
        }

        Usuario conductor = usuarioRepository.findByCedula(disponibilidadDTO.getCedulaConductor())
                .orElseThrow(() -> new AppLogicException("El conductor no existe"));

        Vehiculo vehiculo = conductor.getVehiculos().stream()
                .filter(v -> v.getPlaca().equals(disponibilidadDTO.getPlacaVehiculo()))
                .findFirst()
                .orElseThrow(() -> new AppLogicException("El vehículo no pertenece al conductor"));

        boolean overlap = vehiculo.getDisponibilidades().stream()
                .anyMatch(d -> d.getDia().equals(disponibilidadDTO.getDia()) &&
                        d.getFranjaHoraria().equals(disponibilidadDTO.getFranjaHoraria()));

        if (overlap) {
            throw new AppLogicException("Ya existe disponibilidad en ese horario");
        }

        Disponibilidad disponibilidad = new Disponibilidad();
        disponibilidad.setId(System.currentTimeMillis());
        disponibilidad.setDia(disponibilidadDTO.getDia());
        disponibilidad.setFranjaHoraria(disponibilidadDTO.getFranjaHoraria());
        disponibilidad.setTipoTransporte(disponibilidadDTO.getTipoTransporte());

        if (vehiculo.getDisponibilidades() == null) {
            vehiculo.setDisponibilidades(new java.util.ArrayList<>());
        }
        vehiculo.getDisponibilidades().add(disponibilidad);

        usuarioRepository.save(conductor);
        return disponibilidad.getId();
    }

    @Transactional
    public void modificarDisponibilidad(DisponibilidadDTO disponibilidadDTO) {
        if (disponibilidadDTO.getIdDisponibilidad() == null) {
            throw new AppLogicException("El ID de la disponibilidad es requerido para modificar");
        }

        Usuario conductor = usuarioRepository.findByCedula(disponibilidadDTO.getCedulaConductor())
                .orElseThrow(() -> new AppLogicException("El conductor no existe"));

        Vehiculo vehiculo = conductor.getVehiculos().stream()
                .filter(v -> v.getPlaca().equals(disponibilidadDTO.getPlacaVehiculo()))
                .findFirst()
                .orElseThrow(() -> new AppLogicException("El vehículo no pertenece al conductor"));

        Disponibilidad disponibilidad = vehiculo.getDisponibilidades().stream()
                .filter(d -> d.getId() != null && d.getId().equals(disponibilidadDTO.getIdDisponibilidad()))
                .findFirst()
                .orElseThrow(() -> new AppLogicException(
                        "La disponibilidad con ID " + disponibilidadDTO.getIdDisponibilidad() + " no existe"));

        disponibilidad.setDia(disponibilidadDTO.getDia());
        disponibilidad.setFranjaHoraria(disponibilidadDTO.getFranjaHoraria());
        disponibilidad.setTipoTransporte(disponibilidadDTO.getTipoTransporte());

        usuarioRepository.save(conductor);
    }
}
