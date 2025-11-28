package com.sistrans.config;

import com.sistrans.entity.Ciudad;
import com.sistrans.entity.PuntoTrayecto;
import com.sistrans.entity.Usuario;
import com.sistrans.entity.Vehiculo;
import com.sistrans.repository.CiudadRepository;
import com.sistrans.repository.PuntoTrayectoRepository;
import com.sistrans.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(UsuarioRepository usuarioRepository,
            PuntoTrayectoRepository puntoTrayectoRepository,
            CiudadRepository ciudadRepository) {
        return args -> {
            // Clear existing data? Maybe not for production, but for dev/demo yes.
            // usuarioRepository.deleteAll();
            // puntoTrayectoRepository.deleteAll();
            // ciudadRepository.deleteAll();

            if (ciudadRepository.count() == 0) {
                ciudadRepository.save(new Ciudad("Bogotá"));
                ciudadRepository.save(new Ciudad("Medellín"));
                ciudadRepository.save(new Ciudad("Cali"));
            }

            if (puntoTrayectoRepository.count() == 0) {
                puntoTrayectoRepository.save(new PuntoTrayecto(1L, "Calle 123", "Bogotá", "4.6,-74.0", "PARTIDA"));
                puntoTrayectoRepository.save(new PuntoTrayecto(2L, "Carrera 45", "Bogotá", "4.7,-74.1", "DESTINO"));
                puntoTrayectoRepository.save(new PuntoTrayecto(3L, "Calle 10", "Medellín", "6.2,-75.5", "AMBOS"));
            }

            if (usuarioRepository.count() == 0) {
                // Conductor
                Usuario conductor = new Usuario();
                conductor.setCedula(1001L);
                conductor.setNombre("Juan Perez");
                conductor.setCorreo("juan@mail.com");
                conductor.setCelular("3001234567");
                conductor.setRol("CONDUCTOR");

                Vehiculo v = new Vehiculo("ABC-123", "Automovil", "Chevrolet", 2020, "Rojo", "Bogotá", 4, "ESTANDAR");
                conductor.setVehiculos(Arrays.asList(v));

                usuarioRepository.save(conductor);

                // Usuario Servicio
                Usuario usuario = new Usuario();
                usuario.setCedula(2001L);
                usuario.setNombre("Maria Lopez");
                usuario.setCorreo("maria@mail.com");
                usuario.setCelular("3109876543");
                usuario.setRol("SERVICIOS");

                usuarioRepository.save(usuario);
            }
        };
    }
}
