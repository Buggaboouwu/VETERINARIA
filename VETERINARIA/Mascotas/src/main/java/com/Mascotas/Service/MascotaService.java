package com.Mascotas.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.Mascotas.Entity.Mascota;
import com.Mascotas.Repository.MascotaRepository;

@Service
public class MascotaService {

	 @Autowired
	    private MascotaRepository repo;

	    public List<Mascota> listar() {
	        return repo.findAll(Sort.by(Sort.Direction.ASC, "nombre"));
	    }

	    public void guardar(Mascota mascota) {
	        repo.save(mascota);
	    }

	    public void editar(Mascota mascota) {
	        repo.save(mascota);
	    }

	    public void eliminar(int idMascota) {
	        repo.deleteById(idMascota);
	    }

	    public Mascota buscar(int idMascota) {
	        return repo.findById(idMascota).orElse(null);
	    }

	    public boolean existeNombre(String nombre) {
	        return repo.existsByNombre(nombre);
	    }

	    public List<Mascota> listarPorCliente(int clienteId) {
	        return repo.findByClienteId(clienteId);
	    }

	    public List<Mascota> listarPorResponsable(int responsableId) {
	        return repo.findByResponsableId(responsableId);
	    }

	    public List<Mascota> listarPorVeterinaria(int veterinariaId) {
	        return repo.findByVeterinariaId(veterinariaId);
	    }
}
