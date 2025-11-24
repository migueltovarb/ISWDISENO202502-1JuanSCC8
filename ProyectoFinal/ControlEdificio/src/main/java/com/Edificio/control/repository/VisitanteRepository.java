package com.Edificio.control.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.Edificio.control.model.Visitante;
import java.util.Optional;

@Repository
public interface VisitanteRepository extends MongoRepository<Visitante, String> {
    
    
    Optional<Visitante> findByIdentificacion(String identificacion);
    
    
    boolean existsByIdentificacion(String identificacion);
}