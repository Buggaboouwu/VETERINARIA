package com.Veterinaria.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Veterinaria.Entity.Veterinaria;

public interface VeterinariaRepository extends JpaRepository<Veterinaria, Integer> {
	
	public boolean existsByNombre(String nombre);
    public boolean existsByTelefono(Long telefono);
	

}
