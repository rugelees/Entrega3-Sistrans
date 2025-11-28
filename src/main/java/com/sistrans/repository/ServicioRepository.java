package com.sistrans.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.sistrans.entity.Servicio;
import java.util.List;

@Repository
public interface ServicioRepository extends MongoRepository<Servicio, Long> {

    List<Servicio> findByCedulaSolicitante(Long cedulaSolicitante);

    List<Servicio> findByCedulaConductor(Long cedulaConductor);
}
