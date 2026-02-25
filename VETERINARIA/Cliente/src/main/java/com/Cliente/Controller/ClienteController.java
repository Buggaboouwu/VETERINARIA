package com.Cliente.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
//import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Cliente.Entity.Cliente;
import com.Cliente.Server.ClienteService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(path = "/cliente")
//@CrossOrigin

public class ClienteController {
	 @Autowired
	    private ClienteService service;

	    @GetMapping
	    public ResponseEntity<?> listar() {
	        if (service.listar().isEmpty()) {
	            return ResponseEntity.noContent().build();
	        }
	        return ResponseEntity.ok(service.listar());
	    }

	    @PostMapping
	    public ResponseEntity<?> guardar(@Valid @RequestBody Cliente cliente, BindingResult result) {
	        if (result.hasErrors()) {
	            return ResponseEntity.badRequest().body(result.getAllErrors().get(0).getDefaultMessage());
	        }
	        if (service.existeNombre(cliente.getNombre())) {
	            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe ese nombre");
	        }
	        if (service.existeContacto(cliente.getContacto())) {
	            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe ese contacto");
	        }
	        service.guardar(cliente);
	        return ResponseEntity.status(HttpStatus.CREATED).body("Registrado con exito");
	    }

	    @GetMapping("/{id}")
	    public ResponseEntity<?> buscar(@PathVariable Integer id) {
	        Cliente cliente = service.buscar(id);
	        if (cliente == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
	        }
	        return ResponseEntity.ok(cliente);
	    }

	    @PutMapping("/{id}")
	    public ResponseEntity<?> editar(@PathVariable Integer id, @Valid @RequestBody Cliente cliente, BindingResult result) {
	        if (result.hasErrors()) {
	            return ResponseEntity.badRequest().body(result.getAllErrors().get(0).getDefaultMessage());
	        }
	        if (service.buscar(id) == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
	        }
	        cliente.setIdCliente(id);
	        service.editar(cliente);
	        return ResponseEntity.ok("Cliente actualizado exitosamente");
	    }
	    @DeleteMapping("/{id}")
	    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
	        if (service.buscar(id) == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
	        }
	        service.eliminar(id);
	        return ResponseEntity.ok("Cliente eliminado exitosamente");
	    }
	    
	    @GetMapping("/veterinaria/{veterinariaId}")
	    public ResponseEntity<?> listarPorVeterinaria(@PathVariable Integer veterinariaId) {
	        List<Cliente> clientes = service.listarPorVeterinaria(veterinariaId);
	        if (clientes.isEmpty()) {
	            return ResponseEntity.noContent().build();
	        }
	        return ResponseEntity.ok(clientes);
	    }

}
