package com.Mascotas.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Mascotas.Entity.Mascota;

public interface MascotaRepository extends JpaRepository<Mascota, Integer>{

	public boolean existsByNombre(String nombre);
    public List<Mascota> findByClienteId(Integer clienteId);
    public List<Mascota> findByResponsableId(Integer responsableId);
    public List<Mascota> findByVeterinariaId(Integer veterinariaId);
	
}
