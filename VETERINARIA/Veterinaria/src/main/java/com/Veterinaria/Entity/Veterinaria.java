package com.Veterinaria.Entity;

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
public class Veterinaria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idVeterinaria;

    @NotBlank(message = "El nombre es obligatorio")
    @Pattern(regexp = "^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$", message = "Solo se permiten letras")
    private String nombre;

    @NotBlank(message = "La dirección es obligatoria")
    private String direccion;

    @NotNull(message = "El teléfono es obligatorio")
    @Min(value = 1000000000L, message = "El teléfono debe tener 10 dígitos")
    @Max(value = 9999999999L, message = "El teléfono debe tener 10 dígitos")
    private Long telefono;
	    
	    public Veterinaria () {
	    	
	    }

		public Veterinaria(Integer idVeterinaria, String nombre, String direccion, Long telefono) {
			super();
			this.idVeterinaria = idVeterinaria;
			this.nombre = nombre;
			this.direccion = direccion;
			this.telefono = telefono;
		}

		public Integer getIdVeterinaria() {
			return idVeterinaria;
		}

		public void setIdVeterinaria(Integer idVeterinaria) {
			this.idVeterinaria = idVeterinaria;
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

		public Long getTelefono() {
			return telefono;
		}

		public void setTelefono(Long telefono) {
			this.telefono = telefono;
		}

		@Override
		public String toString() {
			return "Veterinaria [idVeterinaria=" + idVeterinaria + ", nombre=" + nombre + ", direccion=" + direccion
					+ ", telefono=" + telefono + "]";
		}
	    
	    
	
}
