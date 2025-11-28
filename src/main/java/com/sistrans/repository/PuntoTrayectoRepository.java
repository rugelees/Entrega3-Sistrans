package com.sistrans.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.sistrans.entity.PuntoTrayecto;

@Repository
public interface PuntoTrayectoRepository extends MongoRepository<PuntoTrayecto, Long> {
}
