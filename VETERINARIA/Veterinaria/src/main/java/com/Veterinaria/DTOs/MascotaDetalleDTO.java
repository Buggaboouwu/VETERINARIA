package com.Veterinaria.DTOs;

import com.Veterinaria.Entity.Veterinaria;

public class MascotaDetalleDTO {
    private Integer idMascota;
    private String nombre;
    private String raza;
    private Integer edad;
    private String razonCita;
    private ClienteDTO cliente;
    private ResponsableDTO responsable;
    private Veterinaria veterinaria;

    public MascotaDetalleDTO() {}

    public Integer getIdMascota() { return idMascota; }
    public void setIdMascota(Integer idMascota) { this.idMascota = idMascota; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getRaza() { return raza; }
    public void setRaza(String raza) { this.raza = raza; }

    public Integer getEdad() { return edad; }
    public void setEdad(Integer edad) { this.edad = edad; }

    public String getRazonCita() { return razonCita; }
    public void setRazonCita(String razonCita) { this.razonCita = razonCita; }

    public ClienteDTO getCliente() { return cliente; }
    public void setCliente(ClienteDTO cliente) { this.cliente = cliente; }

    public ResponsableDTO getResponsable() { return responsable; }
    public void setResponsable(ResponsableDTO responsable) { this.responsable = responsable; }

    
    public Veterinaria getVeterinaria() { return veterinaria; }
    public void setVeterinaria(Veterinaria veterinaria) { this.veterinaria = veterinaria; }
}