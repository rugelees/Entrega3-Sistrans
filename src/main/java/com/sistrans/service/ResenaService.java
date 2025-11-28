package com.sistrans.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sistrans.dto.ResenaDTO;
import com.sistrans.entity.Resena;
import com.sistrans.entity.Usuario;
import com.sistrans.entity.Servicio;
import com.sistrans.repository.ResenaRepository;
import com.sistrans.repository.UsuarioRepository;
import com.sistrans.repository.ServicioRepository;
import com.sistrans.exception.AppLogicException;

@Service
public class ResenaService {

    @Autowired
    private ResenaRepository resenaRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ServicioRepository servicioRepository;

    @Transactional
    public void crearResena(ResenaDTO resenaDTO) {
        if (resenaDTO.getCedulaAutor() == null) {
            throw new AppLogicException("La cédula del autor es requerida");
        }
        if (resenaDTO.getCedulaEvaluado() == null) {
            throw new AppLogicException("La cédula del evaluado es requerida");
        }
        if (resenaDTO.getIdServicio() == null) {
            throw new AppLogicException("El ID del servicio es requerido");
        }
        if (resenaDTO.getEvaluacionNum() == null || resenaDTO.getEvaluacionNum() < 0
                || resenaDTO.getEvaluacionNum() > 5) {
            throw new AppLogicException("La evaluación debe ser un número entre 0 y 5");
        }

        Usuario autor = usuarioRepository.findByCedula(resenaDTO.getCedulaAutor())
                .orElseThrow(() -> new AppLogicException("El usuario autor no existe"));

        String rolUsuario = autor.getRol();

        Long idServicio = resenaDTO.getIdServicio();

        if ("SERVICIOS".equals(rolUsuario)) {
            crearResenaServicio(resenaDTO, idServicio);
        } else if ("CONDUCTOR".equals(rolUsuario)) {
            crearResenaConductor(resenaDTO, idServicio);
        } else {
            throw new AppLogicException("Rol de usuario no válido para crear reseñas");
        }
    }

    private void crearResenaServicio(ResenaDTO resenaDTO, Long idServicio) {
        Servicio servicio = servicioRepository.findById(idServicio)
                .orElseThrow(() -> new AppLogicException("El servicio no existe"));

        if (!servicio.getCedulaSolicitante().equals(resenaDTO.getCedulaAutor())) {
            throw new AppLogicException("El usuario no solicitó este servicio");
        }

        Resena resena = new Resena();
        resena.setEvaluacionNum(resenaDTO.getEvaluacionNum());
        resena.setComentario(resenaDTO.getComentario());
        resena.setCedulaAutor(resenaDTO.getCedulaAutor());
        resena.setCedulaEvaluado(resenaDTO.getCedulaEvaluado());
        resena.setIdServicio(idServicio);

        resenaRepository.save(resena);
    }

    private void crearResenaConductor(ResenaDTO resenaDTO, Long idServicio) {
        Servicio servicio = servicioRepository.findById(idServicio)
                .orElseThrow(() -> new AppLogicException("El servicio no existe"));

        if (!servicio.getCedulaConductor().equals(resenaDTO.getCedulaAutor())) {
            throw new AppLogicException("El usuario no fue el conductor de este servicio");
        }

        Resena resena = new Resena();
        resena.setEvaluacionNum(resenaDTO.getEvaluacionNum());
        resena.setComentario(resenaDTO.getComentario());
        resena.setCedulaAutor(resenaDTO.getCedulaAutor());
        resena.setCedulaEvaluado(resenaDTO.getCedulaEvaluado());
        resena.setIdServicio(idServicio);

        resenaRepository.save(resena);
    }
}
