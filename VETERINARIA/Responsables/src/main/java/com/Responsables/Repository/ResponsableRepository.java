package com.Responsables.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Responsables.Entity.Responsables;

public interface ResponsableRepository extends JpaRepository<Responsables, Integer> {

	
	public boolean existsByNombre(String nombre);
    public boolean existsByContacto(Long contacto);
    public List<Responsables> findByVeterinariaId(Integer veterinariaId);
}
