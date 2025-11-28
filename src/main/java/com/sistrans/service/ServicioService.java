package com.sistrans.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistrans.entity.SolicitudServicio;
import com.sistrans.entity.Servicio;
import com.sistrans.entity.Usuario;
import com.sistrans.entity.PuntoTrayecto;
import com.sistrans.repository.ServicioRepository;
import com.sistrans.repository.UsuarioRepository;
import com.sistrans.repository.PuntoTrayectoRepository;
import com.sistrans.exception.AppLogicException;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@Service
public class ServicioService {

    @Autowired
    private ServicioRepository servicioRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PuntoTrayectoRepository puntoTrayectoRepository;

    @Transactional
    public Servicio crearServicio(SolicitudServicio solicitud) {

        Usuario solicitante = usuarioRepository.findByCedula(solicitud.getCedulaSolicitante())
                .orElseThrow(() -> new AppLogicException("El usuario solicitante no existe"));

        if ("TARJETA".equals(solicitud.getMetodoPago())) {
            if (solicitante.getTarjetaCredito() == null ||
                    !solicitante.getTarjetaCredito().getNumero().equals(solicitud.getNumeroTarjeta())) {
                throw new AppLogicException("Medio de pago no válido o no pertenece al usuario.");
            }
        }

        PuntoTrayecto puntoPartida = new PuntoTrayecto();
        puntoPartida.setIdPunto(System.currentTimeMillis()); // Simple ID generation
        puntoPartida.setDireccion(solicitud.getDireccionPartida());
        puntoPartida.setCiudad(solicitud.getCiudadPartida());
        puntoPartida.setCoordenadas(solicitud.getLatitudPartida() + "," + solicitud.getLongitudPartida());
        puntoPartida.setTipoPunto("PARTIDA");
        puntoTrayectoRepository.save(puntoPartida);

        PuntoTrayecto puntoDestino = new PuntoTrayecto();
        puntoDestino.setIdPunto(System.currentTimeMillis() + 1);
        puntoDestino.setDireccion(solicitud.getDireccionDestino());
        puntoDestino.setCiudad(solicitud.getCiudadDestino());
        puntoDestino.setCoordenadas(solicitud.getLatitudDestino() + "," + solicitud.getLongitudDestino());
        puntoDestino.setTipoPunto("DESTINO");
        puntoTrayectoRepository.save(puntoDestino);

        Usuario conductor = buscarConductorDisponible(solicitud.getTipoServicio(), solicitud.getCiudadPartida());
        if (conductor == null) {
            throw new AppLogicException(
                    "No hay conductores disponibles en " + solicitud.getCiudadPartida() + " para este servicio.");
        }

        conductor.setEstado("OCUPADO");
        usuarioRepository.save(conductor);

        if (conductor.getVehiculos() == null || conductor.getVehiculos().isEmpty()) {
            throw new AppLogicException("El conductor asignado no tiene vehículos registrados.");
        }
        String placaVehiculo = conductor.getVehiculos().get(0).getPlaca(); // Simplified
        double costoTotal = calcularCostoEstimado(solicitud.getTipoServicio(), placaVehiculo);

        Servicio servicio = new Servicio();
        servicio.setCedulaSolicitante(solicitud.getCedulaSolicitante());
        servicio.setCedulaConductor(conductor.getCedula());
        servicio.setPlacaVehiculo(placaVehiculo);
        servicio.setPuntoPartida(puntoPartida);
        servicio.setPuntosDestino(List.of(puntoDestino));

        if ("TARJETA".equals(solicitud.getMetodoPago())) {
            servicio.setTarjetaCredito(solicitud.getNumeroTarjeta());
        } else {
            servicio.setTarjetaCredito("EFECTIVO");
        }

        servicio.setTipo(solicitud.getTipoServicio());
        servicio.setCostoTotal(costoTotal);
        servicio.setFechaHoraInicio(LocalDateTime.now());

        servicio.setNivelTransporte(solicitud.getNivelTransporte());
        servicio.setNombreRestaurante(solicitud.getNombreRestaurante());
        servicio.setPesoCarga(solicitud.getPesoCarga());

        long count = servicioRepository.count();
        long newId = count + 201;
        servicio.setId(newId);

        return servicioRepository.save(servicio);
    }

    private Usuario buscarConductorDisponible(String tipoServicio, String ciudad) {
        List<Usuario> disponibles = usuarioRepository.findAvailableDrivers();
        if (disponibles.isEmpty()) {
            return null;
        }

        List<Usuario> conductoresEnCiudad = disponibles.stream()
                .filter(u -> u.getVehiculos().stream().anyMatch(v -> v.getCiudadPlaca().equalsIgnoreCase(ciudad)))
                .toList();

        if (conductoresEnCiudad.isEmpty()) {
            return null;
        }

        return conductoresEnCiudad.get(new Random().nextInt(conductoresEnCiudad.size()));
    }

    private double calcularDistancia(String coord1, String coord2) {
        try {
            String[] c1 = coord1.split(",");
            String[] c2 = coord2.split(",");
            double lat1 = Double.parseDouble(c1[0].trim());
            double lon1 = Double.parseDouble(c1[1].trim());
            double lat2 = Double.parseDouble(c2[0].trim());
            double lon2 = Double.parseDouble(c2[1].trim());

            final int R = 6371;
            double latDistance = Math.toRadians(lat2 - lat1);
            double lonDistance = Math.toRadians(lon2 - lon1);
            double a = Math.sin(latDistance / 2) * Math.sin(latDistance / 2)
                    + Math.cos(Math.toRadians(lat1)) * Math.cos(Math.toRadians(lat2))
                            * Math.sin(lonDistance / 2) * Math.sin(lonDistance / 2);
            double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
            double distance = R * c;

            return Math.round(distance * 100.0) / 100.0;
        } catch (Exception e) {
            return 0.0;
        }
    }

    private double calcularCostoFinal(Servicio servicio, double distancia) {
        double tarifaBase = 0;
        double costoPorKm = 0;
        double multiplicador = 1.0;
        double recargos = 0;

        String tipoServicio = servicio.getTipo();

        if ("TRANSPORTE_PASAJEROS".equalsIgnoreCase(tipoServicio)) {
            tarifaBase = 5000;
            costoPorKm = 2000;

            String nivel = servicio.getNivelTransporte();
            if ("CONFORT".equalsIgnoreCase(nivel)) {
                multiplicador = 1.3;
            } else if ("LARGE".equalsIgnoreCase(nivel)) {
                multiplicador = 1.5;
            }

        } else if ("ENTREGA_COMIDA".equalsIgnoreCase(tipoServicio)) {
            tarifaBase = 3000;
            costoPorKm = 1500;
            if (servicio.getNombreRestaurante() != null &&
                    servicio.getNombreRestaurante().toLowerCase().contains("gourmet")) {
                recargos = 2000;
            }

        } else if ("TRANSPORTE_MERCANCIA".equalsIgnoreCase(tipoServicio)) {
            tarifaBase = 10000;
            costoPorKm = 3000;

            if (servicio.getPesoCarga() != null) {
                recargos = servicio.getPesoCarga() * 100;
            }
        } else {
            tarifaBase = 5000;
            costoPorKm = 2000;
        }

        return (tarifaBase + (costoPorKm * distancia)) * multiplicador + recargos;
    }

    private double calcularCostoEstimado(String tipoServicio, String placaVehiculo) {
        Servicio dummy = new Servicio();
        dummy.setTipo(tipoServicio);
        dummy.setNivelTransporte("ESTANDAR");
        return calcularCostoFinal(dummy, 5.0);
    }

    @Transactional
    public Servicio finalizarServicio(Long idServicio) {
        Servicio servicio = servicioRepository.findById(idServicio)
                .orElseThrow(() -> new AppLogicException("El servicio no existe"));

        if (servicio.getFechaHoraFin() != null) {
            throw new AppLogicException("El servicio ya fue finalizado.");
        }

        String coordPartida = servicio.getPuntoPartida().getCoordenadas();
        String coordDestino = servicio.getPuntosDestino().get(0).getCoordenadas();

        double distancia = calcularDistancia(coordPartida, coordDestino);
        double costoTotal = calcularCostoFinal(servicio, distancia);

        servicio.setDistancia(distancia + " km");
        servicio.setCostoTotal(costoTotal);
        servicio.setFechaHoraFin(LocalDateTime.now());

        servicioRepository.save(servicio);

        Usuario conductor = usuarioRepository.findByCedula(servicio.getCedulaConductor())
                .orElse(null);
        if (conductor != null) {
            conductor.setEstado(null);
            usuarioRepository.save(conductor);
        }

        return servicio;
    }
}
