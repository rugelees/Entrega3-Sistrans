package com.sistrans.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import com.sistrans.entity.Usuario;
import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends MongoRepository<Usuario, String> {

    Optional<Usuario> findByCedula(Long cedula);

    @Query("{ 'rol': 'CONDUCTOR', 'estado': ?0 }")
    List<Usuario> findByRolAndEstado(String rol, String estado);

    // For finding available drivers (simplified, more complex logic might be needed
    // for location/availability)
    @Query("{ 'rol': 'CONDUCTOR', 'estado': null }")
    List<Usuario> findAvailableDrivers();
}
