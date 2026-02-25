package com.Veterinaria.DTOs;

public class MascotaDTO {
	private Integer idMascota;
    private String nombre;
    private String raza;
    private Integer edad;
    private String razonCita;
    private Integer clienteId;
    private Integer responsableId;

    public MascotaDTO() {}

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

    public Integer getClienteId() { return clienteId; }
    public void setClienteId(Integer clienteId) { this.clienteId = clienteId; }

    public Integer getResponsableId() { return responsableId; }
    public void setResponsableId(Integer responsableId) { this.responsableId = responsableId; }

 // En MascotaDTO agrega:
    private Integer veterinariaId;

    public Integer getVeterinariaId() { return veterinariaId; }
    public void setVeterinariaId(Integer veterinariaId) { this.veterinariaId = veterinariaId; }
}
