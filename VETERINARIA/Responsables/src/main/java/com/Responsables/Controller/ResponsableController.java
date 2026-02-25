package com.Responsables.Controller;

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

import com.Responsables.Entity.Responsables;
import com.Responsables.Service.ResponsableService;

import jakarta.validation.Valid;

@RestController
@RequestMapping(path = "/responsable")
//@CrossOrigin
public class ResponsableController {
	
	@Autowired
	
    private ResponsableService service;

    @GetMapping
    public ResponseEntity<?> listar() {
        if (service.listar().isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(service.listar());
    }

    @PostMapping
    public ResponseEntity<?> guardar(@Valid @RequestBody Responsables responsables, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(result.getAllErrors().get(0).getDefaultMessage());
        }
        if (service.existeNombre(responsables.getNombre())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe ese nombre");
        }
        if (service.existeContacto(responsables.getContacto())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Ya existe ese contacto");
        }
        service.guardar(responsables);
        return ResponseEntity.status(HttpStatus.CREATED).body("Registrado con exito");
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscar(@PathVariable Integer id) {
        Responsables responsable = service.buscar(id);
        if (responsable == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        return ResponseEntity.ok(responsable);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> editar(@PathVariable Integer id, @Valid @RequestBody Responsables responsables, BindingResult result) {
        if (result.hasErrors()) {
            return ResponseEntity.badRequest().body(result.getAllErrors().get(0).getDefaultMessage());
        }
        if (service.buscar(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        responsables.setIdResponsable(id);
        service.editar(responsables);
        return ResponseEntity.ok("Responsable actualizado exitosamente");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Integer id) {
        if (service.buscar(id) == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existe");
        }
        service.eliminar(id);
        return ResponseEntity.ok("Responsable eliminado exitosamente");
    }

    @GetMapping("/veterinaria/{veterinariaId}")
    public ResponseEntity<?> listarPorVeterinaria(@PathVariable Integer veterinariaId) {
        List<Responsables> responsables = service.listarPorVeterinaria(veterinariaId);
        if (responsables.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(responsables);
    }

}
