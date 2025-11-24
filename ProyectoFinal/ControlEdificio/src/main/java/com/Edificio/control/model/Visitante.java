package com.Edificio.control.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "visitantes")
public class Visitante {
    
    @Id
    private String id;
    private String nombre;
    private String identificacion;
    private String empresa;
    private String motivo;
    private String foto; 
    
    
    public Visitante() {
    }
    
    
    public Visitante(String nombre, String identificacion, String empresa, String motivo, String foto) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.empresa = empresa;
        this.motivo = motivo;
        this.foto = foto;
    }
    
    
    public String getId() {
        return id;
    }
    
    public void setId(String id) {
        this.id = id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getIdentificacion() {
        return identificacion;
    }
    
    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }
    
    public String getEmpresa() {
        return empresa;
    }
    
    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }
    
    public String getMotivo() {
        return motivo;
    }
    
    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
    
    public String getFoto() {
        return foto;
    }
    
    public void setFoto(String foto) {
        this.foto = foto;
    }
}