package com.sistrans.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import com.sistrans.entity.Ciudad;

@Repository
public interface CiudadRepository extends MongoRepository<Ciudad, String> {
}
