package com.Veterinaria.DTOs;

public class ClienteDTO {
	
	 private Integer idCliente;
	    private String nombre;
	    private String direccion;
	    private Long contacto;

	    public ClienteDTO() {}

	    public Integer getIdCliente() { return idCliente; }
	    public void setIdCliente(Integer idCliente) { this.idCliente = idCliente; }

	    public String getNombre() { return nombre; }
	    public void setNombre(String nombre) { this.nombre = nombre; }

	    public String getDireccion() { return direccion; }
	    public void setDireccion(String direccion) { this.direccion = direccion; }

	    public Long getContacto() { return contacto; }
	    public void setContacto(Long contacto) { this.contacto = contacto; }

	    

}
