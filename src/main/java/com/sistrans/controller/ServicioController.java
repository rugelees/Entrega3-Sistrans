package com.sistrans.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.sistrans.entity.SolicitudServicio;
import com.sistrans.entity.Servicio;
import com.sistrans.service.ServicioService;

@RestController
@RequestMapping("/servicios")
public class ServicioController {

    @Autowired
    private ServicioService servicioService;

    @PostMapping("/solicitar")
    public ResponseEntity<Object> solicitarServicio(@RequestBody SolicitudServicio solicitud) {
        try {
            Servicio nuevoServicio = servicioService.crearServicio(solicitud);
            return new ResponseEntity<>(nuevoServicio, HttpStatus.CREATED);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    @PutMapping("/{id}/finalizar")
    public ResponseEntity<Object> finalizarServicio(@PathVariable Long id) {
        try {
            servicioService.finalizarServicio(id);
            return new ResponseEntity<>("Servicio finalizado exitosamente", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }
}
