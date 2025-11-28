package com.sistrans.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistrans.dto.VehiculoDTO;
import com.sistrans.entity.Usuario;
import com.sistrans.entity.Vehiculo;
import com.sistrans.repository.UsuarioRepository;
import com.sistrans.exception.AppLogicException;

@Service
public class VehiculoService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Transactional
    public void crearVehiculo(VehiculoDTO vehiculoDTO) {
        Usuario conductor = usuarioRepository.findByCedula(vehiculoDTO.getCedulaDueno())
                .orElseThrow(() -> new AppLogicException(
                        "El conductor con cédula " + vehiculoDTO.getCedulaDueno() + " no existe"));

        if (!"CONDUCTOR".equals(conductor.getRol())) {
            throw new AppLogicException("El usuario no tiene rol de conductor");
        }

        Vehiculo vehiculo = new Vehiculo();
        vehiculo.setPlaca(vehiculoDTO.getPlaca());
        vehiculo.setTipo(vehiculoDTO.getTipo());
        vehiculo.setMarca(vehiculoDTO.getMarca());
        vehiculo.setModelo(vehiculoDTO.getModelo());
        vehiculo.setColor(vehiculoDTO.getColor());
        vehiculo.setCiudadPlaca(vehiculoDTO.getCiudadPlaca());
        vehiculo.setCapacidadPasajero(vehiculoDTO.getCapacidadPasajero());
        vehiculo.setNivelTransporte(vehiculoDTO.getNivelTransporte());

        if (conductor.getVehiculos() == null) {
            conductor.setVehiculos(new java.util.ArrayList<>());
        }

        boolean exists = conductor.getVehiculos().stream()
                .anyMatch(v -> v.getPlaca().equals(vehiculoDTO.getPlaca()));
        if (exists) {
            throw new AppLogicException(
                    "El vehículo con placa " + vehiculoDTO.getPlaca() + " ya está registrado para este conductor");
        }

        conductor.getVehiculos().add(vehiculo);
        usuarioRepository.save(conductor);
    }
}
