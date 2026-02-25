package com.Cliente.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

@Entity
@Table
public class Cliente {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer idCliente;

@NotBlank(message = "El nombre es obligatorio")
@Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$", message = "Solo letras")
private String nombre;

@NotBlank(message = "La dirección es obligatoria")
private String direccion;

@NotNull(message = "El contacto es obligatorio")
@Min(value = 1000000000L, message = "El contacto debe tener 10 dígitos")
@Max(value = 9999999999L, message = "El contacto debe tener 10 dígitos")
private Long contacto;

private Integer veterinariaId;
    
    public Cliente() {
    	
    }

	public Cliente(Integer idCliente, String nombre, String direccion, Long contacto, Integer veterinariaId) {
		super();
		this.idCliente = idCliente;
		this.nombre = nombre;
		this.direccion = direccion;
		this.contacto = contacto;
		this.veterinariaId = veterinariaId;
	}

	public Integer getIdCliente() {
		return idCliente;
	}

	public void setIdCliente(Integer idCliente) {
		this.idCliente = idCliente;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public Long getContacto() {
		return contacto;
	}

	public void setContacto(Long contacto) {
		this.contacto = contacto;
	}

	public Integer getVeterinariaId() {
		return veterinariaId;
	}

	public void setVeterinariaId(Integer veterinariaId) {
		this.veterinariaId = veterinariaId;
	}

	@Override
	public String toString() {
		return "Cliente [idCliente=" + idCliente + ", nombre=" + nombre + ", direccion=" + direccion + ", contacto="
				+ contacto + ", veterinariaId=" + veterinariaId + "]";
	}
    
    
}