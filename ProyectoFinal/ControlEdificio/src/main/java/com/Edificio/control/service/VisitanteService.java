package com.Edificio.control.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.Edificio.control.model.Visitante;
import com.Edificio.control.model.Visita;
import com.Edificio.control.repository.VisitanteRepository;
import com.Edificio.control.repository.VisitaRepository;
import com.Edificio.control.enums.EstadoVisita;

import java.util.List;
import java.util.Optional;

@Service
public class VisitanteService {
    
    @Autowired
    private VisitanteRepository visitanteRepository;
    
    @Autowired
    private VisitaRepository visitaRepository;
    
    
    public Visita registrarEntrada(Visitante visitante, String area) {
        
       
        List<Visita> visitasActivas = visitaRepository.findByVisitante_IdentificacionAndEstado(
            visitante.getIdentificacion(), 
            EstadoVisita.ACTIVO
        );
        
        if (!visitasActivas.isEmpty()) {
            throw new RuntimeException("El visitante ya tiene un ingreso activo sin salida registrada");
        }
        
       
        Visitante visitanteGuardado = visitanteRepository.save(visitante);
        
        
        Visita visita = new Visita(visitanteGuardado, area);
        
        
        return visitaRepository.save(visita);
    }
    
    
    public Visita registrarSalida(String visitaId) {
        Optional<Visita> visitaOpt = visitaRepository.findById(visitaId);
        
        if (!visitaOpt.isPresent()) {
            throw new RuntimeException("Visita no encontrada");
        }
        
        Visita visita = visitaOpt.get();
        
        if (visita.getEstado() == EstadoVisita.FINALIZADO) {
            throw new RuntimeException("Esta visita ya tiene salida registrada");
        }
        
        
        visita.registrarSalida();
        
        
        return visitaRepository.save(visita);
    }
    
    
    public List<Visita> consultarVisitantesActivos() {
        return visitaRepository.findByEstado(EstadoVisita.ACTIVO);
    }
    
    
    public Optional<Visita> buscarVisitaPorId(String id) {
        return visitaRepository.findById(id);
    }
    
    
    public List<Visita> obtenerTodasLasVisitas() {
        return visitaRepository.findAll();
    }
}