package com.Edificio.control.model;

import java.time.LocalDateTime;
import java.time.Duration;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import com.Edificio.control.enums.EstadoVisita;

@Document(collection = "visitas")
public class Visita {
    
    @Id
    private String id;
    private Visitante visitante;
    private LocalDateTime fechaEntrada;
    private LocalDateTime fechaSalida;
    private EstadoVisita estado;
    private String area;
    
    
    public Visita() {
    }
    
    
    public Visita(Visitante visitante, String area) {
        this.visitante = visitante;
        this.fechaEntrada = LocalDateTime.now(); 
        this.estado = EstadoVisita.ACTIVO;
        this.area = area;
    }
    
    
    public String calcularDuracion() {
        if (fechaSalida == null) {
            return "Visita en curso";
        }
        
        Duration duracion = Duration.between(fechaEntrada, fechaSalida);
        long horas = duracion.toHours();
        long minutos = duracion.toMinutes() % 60;
        
        return horas + " horas " + minutos + " minutos";
    }
    
    
    public void registrarSalida() {
        this.fechaSalida = LocalDateTime.now();
        this.estado = EstadoVisita.FINALIZADO;
    }
    
   
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public Visitante getVisitante() {
        return visitante;
    }
    
    public void setVisitante(Visitante visitante) {
        this.visitante = visitante;
    }
    
    public LocalDateTime getFechaEntrada() {
        return fechaEntrada;
    }
    
    public void setFechaEntrada(LocalDateTime fechaEntrada) {
        this.fechaEntrada = fechaEntrada;
    }
    
    public LocalDateTime getFechaSalida() {
        return fechaSalida;
    }
    
    public void setFechaSalida(LocalDateTime fechaSalida) {
        this.fechaSalida = fechaSalida;
    }
    
    public EstadoVisita getEstado() {
        return estado;
    }
    
    public void setEstado(EstadoVisita estado) {
        this.estado = estado;
    }
    
    public String getArea() {
        return area;
    }
    
    public void setArea(String area) {
        this.area = area;
    }
}
