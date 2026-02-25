package com.Veterinaria.Service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.Veterinaria.DTOs.ClienteDTO;
import com.Veterinaria.DTOs.MascotaDTO;
import com.Veterinaria.DTOs.MascotaDetalleDTO;
import com.Veterinaria.DTOs.ResponsableDTO;
import com.Veterinaria.Entity.Veterinaria;
import com.Veterinaria.FeignConfig.ClienteFeignConfig;
import com.Veterinaria.Repository.VeterinariaRepository;

@Service
public class VeterinariaService {
	
	@Autowired
    private VeterinariaRepository repo;

    public List<Veterinaria> listar() {
        return repo.findAll(Sort.by(Sort.Direction.ASC, "nombre"));
    }

    public void guardar(Veterinaria veterinaria) {
        repo.save(veterinaria);
    }

    public void editar(Veterinaria veterinaria) {
        repo.save(veterinaria);
    }

    public void eliminar(int idVeterinaria) {
        repo.deleteById(idVeterinaria);
    }

    public Veterinaria buscar(int idVeterinaria) {
        return repo.findById(idVeterinaria).orElse(null);
    }

    public boolean existeNombre(String nombre) {
        return repo.existsByNombre(nombre);
    }

    public boolean existeTelefono(Long telefono) {
        return repo.existsByTelefono(telefono);
    }
    @Autowired
    private ClienteFeignConfig clienteFC; 
    
    public List<ClienteDTO> listarClientes(int veterinariaId) {
        return clienteFC.listarPorVeterinaria(veterinariaId);

}
    @Autowired
    RestTemplate restTemplate;

    // Responsables por veterinaria
    public List<ResponsableDTO> listarResponsables(int veterinariaId) {
        ResponseEntity<List<ResponsableDTO>> response = restTemplate.exchange(
            "http://localhost:8003/responsable/veterinaria/" + veterinariaId,
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<ResponsableDTO>>() {}
        );
        return response.getBody();
    }

    // Mascotas por veterinaria
    public List<MascotaDetalleDTO> listarMascotas(int veterinariaId) {
      
        ResponseEntity<List<MascotaDTO>> response = restTemplate.exchange(
            "http://localhost:8004/mascota/veterinaria/" + veterinariaId,
            HttpMethod.GET,
            null,
            new ParameterizedTypeReference<List<MascotaDTO>>() {}
        );

        List<MascotaDTO> mascotas = response.getBody();
        if (mascotas == null) return List.of();

        List<MascotaDetalleDTO> detalle = new ArrayList<>();

        for (MascotaDTO m : mascotas) {
            MascotaDetalleDTO dto = new MascotaDetalleDTO();
            dto.setIdMascota(m.getIdMascota());
            dto.setNombre(m.getNombre());
            dto.setRaza(m.getRaza());
            dto.setEdad(m.getEdad());
            dto.setRazonCita(m.getRazonCita());

            try {
                ClienteDTO cliente = restTemplate.getForObject(
                    "http://localhost:8002/cliente/" + m.getClienteId(),
                    ClienteDTO.class);
                dto.setCliente(cliente);
            } catch (Exception e) { dto.setCliente(null); }

            try {
                ResponsableDTO responsable = restTemplate.getForObject(
                    "http://localhost:8003/responsable/" + m.getResponsableId(),
                    ResponsableDTO.class);
                dto.setResponsable(responsable);
            } catch (Exception e) { dto.setResponsable(null); }
            
            try {
                Veterinaria veterinaria = repo.findById(m.getVeterinariaId() != null ? m.getVeterinariaId() : 0).orElse(null);
                dto.setVeterinaria(veterinaria);
            } catch (Exception e) { dto.setVeterinaria(null); }
            detalle.add(dto);
        }

        return detalle;
    }
}