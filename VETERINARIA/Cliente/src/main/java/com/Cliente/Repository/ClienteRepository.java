package com.Cliente.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Cliente.Entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer>{

	// validar que no se duplique por nombre
    public boolean existsByNombre(String nombre);
    
    // validar que no se duplique por contacto
    public boolean existsByContacto(Long contacto);
    
    public List<Cliente> findByVeterinariaId(Integer veterinariaId);
}
