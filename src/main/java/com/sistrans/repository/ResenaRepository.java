package com.sistrans.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.sistrans.entity.Resena;
import java.util.List;

@Repository
public interface ResenaRepository extends MongoRepository<Resena, String> {

    List<Resena> findByCedulaEvaluado(Long cedulaEvaluado);

    List<Resena> findByCedulaAutor(Long cedulaAutor);
}
