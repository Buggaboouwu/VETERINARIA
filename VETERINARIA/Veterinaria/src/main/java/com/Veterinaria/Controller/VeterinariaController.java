package com.Veterinaria.Controller;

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

import com.Veterinaria.DTOs.ClienteDTO;
import com.Veterinaria.DTOs.MascotaDetalleDTO;
import com.Veterinaria.DTOs.ResponsableDTO;
import com.Veterinaria.Entity.Veterinaria;
import com.Veterinaria.Service.VeterinariaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(path = "/veterinaria")
//@CrossOrigin
public class VeterinariaController {
	
	 @Autowired
	    private VeterinariaService service;

	    @GetMapping
	    public ResponseEntity<?> listar() {
	        if (service.listar().isEmpty()) {
	            return ResponseEntity.noContent().build();
	        }
	        return ResponseEntity.ok(service.listar());
	    }

	    @PostMapping
	    public ResponseEntity<?> guardar(@Valid @RequestBody Veterinaria veterinaria, BindingResult result) {
	        if (result.hasErrors()) {
	            return ResponseEntity.badRequest().body(result.getAllErrors().get(0).getDefaultMessage());
	        }
	        if (service.existeNombre(veterinaria.getNombre())) {
	            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe ese nombre");
	        }
	        if (service.existeTelefono(veterinaria.getTelefono())) {
	            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe ese telefono");
	        }
	        service.guardar(veterinaria);
	        return ResponseEntity.status(HttpStatus.CREATED).body("Registrado con exito");
	    }



	    @PutMapping("/{id}")
	    public ResponseEntity<?> editar(@PathVariable Integer id, @Valid @RequestBody Veterinaria veterinaria, BindingResult result) {
	        if (result.hasErrors()) {
	            return ResponseEntity.badRequest().body(result.getAllErrors().get(0).getDefaultMessage());
	        }
	        if (service.buscar(id) == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
	        }
	        veterinaria.setIdVeterinaria(id);
	        service.editar(veterinaria);
	        return ResponseEntity.ok("Veterinaria actualizada exitosamente");
	    }

	    @DeleteMapping("/{id}")
	    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
	        if (service.buscar(id) == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
	        }
	        service.eliminar(id);
	        return ResponseEntity.ok("Veterinaria eliminada exitosamente");
	    }
	    
	    @GetMapping("/clientes/{veterinariaId}")
	    public ResponseEntity<?> clientesPorVeterinaria(@PathVariable Integer veterinariaId) {
	        try {
	            Veterinaria encontrada = service.buscar(veterinariaId);
	            if (encontrada == null) {
	                return ResponseEntity.notFound().build();
	            }
	            List<ClienteDTO> clientes = service.listarClientes(veterinariaId);
	            if (clientes.isEmpty()) {
	                return ResponseEntity.noContent().build();
	            }
	            return ResponseEntity.ok(clientes);
	        } catch (Exception e) {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Servicio de clientes no disponible");
	        }

	    }
	    
	 // Responsables por veterinaria
	    @GetMapping("/responsables/{veterinariaId}")
	    public ResponseEntity<?> responsablesPorVeterinaria(@PathVariable Integer veterinariaId) {
	        try {
	            Veterinaria encontrada = service.buscar(veterinariaId);
	            if (encontrada == null) {
	                return ResponseEntity.notFound().build();
	            }
	            List<ResponsableDTO> responsables = service.listarResponsables(veterinariaId);
	            if (responsables.isEmpty()) {
	                return ResponseEntity.noContent().build();
	            }
	            return ResponseEntity.ok(responsables);
	        } catch (Exception e) {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Servicio de responsables no disponible");
	        }
	    }

	    // Mascotas por veterinaria
	    @GetMapping("/mascotas/{veterinariaId}")
	    public ResponseEntity<?> mascotasPorVeterinaria(@PathVariable Integer veterinariaId) {
	        try {
	            Veterinaria encontrada = service.buscar(veterinariaId);
	            if (encontrada == null) {
	                return ResponseEntity.notFound().build();
	            }
	            List<MascotaDetalleDTO> mascotas = service.listarMascotas(veterinariaId);
	            if (mascotas.isEmpty()) {
	                return ResponseEntity.noContent().build();
	            }
	            return ResponseEntity.ok(mascotas);
	        } catch (Exception e) {
	            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
	                .body("Servicio de mascotas no disponible");
	        }
	    }
	    @GetMapping("/{id}")
	    public ResponseEntity<?> buscar(@PathVariable Integer id) {
	        Veterinaria veterinaria = service.buscar(id);
	        if (veterinaria == null) {
	            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
	        }
	        return ResponseEntity.ok(veterinaria);
	    }
}
