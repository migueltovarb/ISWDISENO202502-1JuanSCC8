package com.Edificio.control.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import com.Edificio.control.model.Visita;
import com.Edificio.control.enums.EstadoVisita;
import java.util.List;

@Repository
public interface VisitaRepository extends MongoRepository<Visita, String> {
    
    
    List<Visita> findByEstado(EstadoVisita estado);
    
    
    List<Visita> findByVisitante_IdentificacionAndEstado(String identificacion, EstadoVisita estado);
}