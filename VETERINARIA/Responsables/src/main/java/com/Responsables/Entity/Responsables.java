package com.Responsables.Entity;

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
public class Responsables {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idResponsable;
	@NotBlank(message = "El nombre es obligatorio")
	@Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$", message = "Solo letras")
	private String nombre;

	@NotNull(message = "El contacto es obligatorio")
	@Min(value = 1000000000L, message = "El contacto debe tener 10 dígitos")
	@Max(value = 9999999999L, message = "El contacto debe tener 10 dígitos")
	private Long contacto;

	private Integer veterinariaId;
    public Responsables() {
    	
    }

	public Responsables(Integer idResponsable, String nombre, Long contacto, Integer veterinariaId) {
		super();
		this.idResponsable = idResponsable;
		this.nombre = nombre;
		this.contacto = contacto;
		this.veterinariaId = veterinariaId;
	}

	public Integer getIdResponsable() {
		return idResponsable;
	}

	public void setIdResponsable(Integer idResponsable) {
		this.idResponsable = idResponsable;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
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
		return "Responsables [idResponsable=" + idResponsable + ", nombre=" + nombre + ", contacto=" + contacto
				+ ", veterinariaId=" + veterinariaId + "]";
	}
    
    

}
