package com.Veterinaria.DTOs;

public class ResponsableDTO {
	
	private Integer idResponsable;
    private String nombre;
    private Long contacto;

    public ResponsableDTO() {}

    public Integer getIdResponsable() { return idResponsable; }
    public void setIdResponsable(Integer idResponsable) { this.idResponsable = idResponsable; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Long getContacto() { return contacto; }
    public void setContacto(Long contacto) { this.contacto = contacto; }

    
}
