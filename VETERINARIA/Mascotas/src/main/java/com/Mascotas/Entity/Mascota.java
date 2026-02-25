package com.Mascotas.Entity;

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
public class Mascota {
	

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idMascota;
    @NotBlank(message = "El nombre es obligatorio")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$", message = "Solo letras")
    private String nombre;

    @NotBlank(message = "La raza es obligatoria")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$", message = "Solo letras")
    private String raza;

    @NotNull(message = "La edad es obligatoria")
    @Min(value = 0, message = "La edad no puede ser negativa")
    @Max(value = 30, message = "Máximo 30 años")
    private Integer edad;

    @NotBlank(message = "La razón de cita es obligatoria")
    private String razonCita;

    private Integer clienteId;
    private Integer responsableId;
    private Integer veterinariaId;
    
    public Mascota () {
    	
    }


	public Mascota(Integer idMascota, String nombre, String raza, Integer edad, String razonCita, Integer clienteId,
			Integer responsableId, Integer veterinariaId) {
		super();
		this.idMascota = idMascota;
		this.nombre = nombre;
		this.raza = raza;
		this.edad = edad;
		this.razonCita = razonCita;
		this.clienteId = clienteId;
		this.responsableId = responsableId;
		this.veterinariaId = veterinariaId;
	}


	public Integer getIdMascota() {
		return idMascota;
	}


	public void setIdMascota(Integer idMascota) {
		this.idMascota = idMascota;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getRaza() {
		return raza;
	}


	public void setRaza(String raza) {
		this.raza = raza;
	}


	public Integer getEdad() {
		return edad;
	}


	public void setEdad(Integer edad) {
		this.edad = edad;
	}


	public String getRazonCita() {
		return razonCita;
	}


	public void setRazonCita(String razonCita) {
		this.razonCita = razonCita;
	}


	public Integer getClienteId() {
		return clienteId;
	}


	public void setClienteId(Integer clienteId) {
		this.clienteId = clienteId;
	}


	public Integer getResponsableId() {
		return responsableId;
	}


	public void setResponsableId(Integer responsableId) {
		this.responsableId = responsableId;
	}


	public Integer getVeterinariaId() {
		return veterinariaId;
	}


	public void setVeterinariaId(Integer veterinariaId) {
		this.veterinariaId = veterinariaId;
	}


	@Override
	public String toString() {
		return "Mascota [idMascota=" + idMascota + ", nombre=" + nombre + ", raza=" + raza + ", edad=" + edad
				+ ", razonCita=" + razonCita + ", clienteId=" + clienteId + ", responsableId=" + responsableId
				+ ", veterinariaId=" + veterinariaId + "]";
	}

    
}
