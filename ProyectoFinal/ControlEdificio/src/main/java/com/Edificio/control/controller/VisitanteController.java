package com.Edificio.control.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.Edificio.control.model.Visitante;
import com.Edificio.control.model.Visita;
import com.Edificio.control.service.VisitanteService;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/visitantes")
@CrossOrigin(origins = "*") 
public class VisitanteController {
    
    @Autowired
    private VisitanteService visitanteService;
    
    
    @PostMapping
    public ResponseEntity<?> registrarEntrada(@RequestBody Map<String, Object> payload) {
        try {
            
            Visitante visitante = new Visitante();
            visitante.setNombre((String) payload.get("nombre"));
            visitante.setIdentificacion((String) payload.get("identificacion"));
            visitante.setEmpresa((String) payload.get("empresa"));
            visitante.setMotivo((String) payload.get("motivo"));
            visitante.setFoto((String) payload.get("foto"));
            
           
            String area = (String) payload.get("area");
            
            
            Visita visita = visitanteService.registrarEntrada(visitante, area);
            
           
            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Visitante registrado exitosamente");
            response.put("visita", visita);
            response.put("duracion", visita.calcularDuracion());
            
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
            
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }
   
    @PutMapping("/{visitaId}/salida")
    public ResponseEntity<?> registrarSalida(@PathVariable String visitaId) {
        try {
            Visita visita = visitanteService.registrarSalida(visitaId);
            
            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Salida registrada exitosamente");
            response.put("visita", visita);
            response.put("duracionTotal", visita.calcularDuracion());
            
            return ResponseEntity.ok(response);
            
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }
    }
   
    @GetMapping("/activos")
    public ResponseEntity<?> consultarActivos() {
        List<Visita> visitasActivas = visitanteService.consultarVisitantesActivos();
        
        Map<String, Object> response = new HashMap<>();
        response.put("total", visitasActivas.size());
        response.put("visitantes", visitasActivas);
        
        return ResponseEntity.ok(response);
    }
   
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable String id) {
        Optional<Visita> visita = visitanteService.buscarVisitaPorId(id);
        
        if (visita.isPresent()) {
            return ResponseEntity.ok(visita.get());
        } else {
            Map<String, String> error = new HashMap<>();
            error.put("error", "Visita no encontrada");
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
        }
    }
    
    @GetMapping
    public ResponseEntity<?> obtenerTodas() {
        List<Visita> visitas = visitanteService.obtenerTodasLasVisitas();
        
        Map<String, Object> response = new HashMap<>();
        response.put("total", visitas.size());
        response.put("visitas", visitas);
        
        return ResponseEntity.ok(response);
    }
}