package com.Mascotas.Controller;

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

import com.Mascotas.Entity.Mascota;
import com.Mascotas.Service.MascotaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(path = "/mascota")
//@CrossOrigin
public class MascotaController {
	
	@Autowired
    private MascotaService service;

    @GetMapping
    public ResponseEntity<?> listar() {
        if (service.listar().isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody Mascota mascota, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(result.getAllErrors().get(0).getDefaultMessage());
        }
        if (service.existeNombre(mascota.getNombre())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe esa mascota");
        }
        service.guardar(mascota);
        return ResponseEntity.status(HttpStatus.CREATED).body("Registrado con exito");
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Integer id) {
        Mascota mascota = service.buscar(id);
        if (mascota == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        return ResponseEntity.ok(mascota);
    }
    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@PathVariable Integer id, @Valid @RequestBody Mascota mascota, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(result.getAllErrors().get(0).getDefaultMessage());
        }
        if (service.buscar(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        mascota.setIdMascota(id);
        service.editar(mascota);
        return ResponseEntity.ok("Mascota actualizada exitosamente");
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        if (service.buscar(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        service.eliminar(id);
        return ResponseEntity.ok("Mascota eliminada exitosamente");
    }

    @GetMapping("/cliente/{clienteId}")
    public ResponseEntity<?> listarPorCliente(@PathVariable Integer clienteId) {
        List<Mascota> mascotas = service.listarPorCliente(clienteId);
        if (mascotas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(mascotas);
    }

    @GetMapping("/responsable/{responsableId}")
    public ResponseEntity<?> listarPorResponsable(@PathVariable Integer responsableId) {
        List<Mascota> mascotas = service.listarPorResponsable(responsableId);
        if (mascotas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(mascotas);
    }

    @GetMapping("/veterinaria/{veterinariaId}")
    public ResponseEntity<?> listarPorVeterinaria(@PathVariable Integer veterinariaId) {
        List<Mascota> mascotas = service.listarPorVeterinaria(veterinariaId);
        if (mascotas.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(mascotas);
    }

}
