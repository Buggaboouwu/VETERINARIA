package com.Cliente.Server;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.Cliente.Entity.Cliente;
import com.Cliente.Repository.ClienteRepository;

@Service
public class ClienteService {

	
	@Autowired
    private ClienteRepository repo;

    public List<Cliente> listar() {
        return repo.findAll(Sort.by(Sort.Direction.ASC, "nombre"));
    }

    public void guardar(Cliente cliente) {
        repo.save(cliente);
    }

    public void editar(Cliente cliente) {
        repo.save(cliente);
    }

    public void eliminar(int idCliente) {
        repo.deleteById(idCliente);
    }

    public Cliente buscar(int idCliente) {
        return repo.findById(idCliente).orElse(null);
    }

    public boolean existeNombre(String nombre) {
        return repo.existsByNombre(nombre);
    }

    public boolean existeContacto(Long contacto) {
        return repo.existsByContacto(contacto);
    }
    public List<Cliente> listarPorVeterinaria(int veterinariaId) {
        return repo.findByVeterinariaId(veterinariaId);
    }
}
