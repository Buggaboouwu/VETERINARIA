package com.Responsables.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.Responsables.Entity.Responsables;
import com.Responsables.Repository.ResponsableRepository;

@Service
public class ResponsableService {
	
	@Autowired
    private ResponsableRepository repo;

    public List<Responsables> listar() {
        return repo.findAll(Sort.by(Sort.Direction.ASC, "nombre"));
    }

    public void guardar(Responsables responsable) {
        repo.save(responsable);
    }

    public void editar(Responsables responsable) {
        repo.save(responsable);
    }

    public void eliminar(int idResponsable) {
        repo.deleteById(idResponsable);
    }

    public Responsables buscar(int idResponsable) {
        return repo.findById(idResponsable).orElse(null);
    }

    public boolean existeNombre(String nombre) {
        return repo.existsByNombre(nombre);
    }

    public boolean existeContacto(Long contacto) {
        return repo.existsByContacto(contacto);
    }

    public List<Responsables> listarPorVeterinaria(int veterinariaId) {
        return repo.findByVeterinariaId(veterinariaId);
    }

}
